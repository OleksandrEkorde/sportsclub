const form = document.getElementById("visit-form");
const modeInput = document.getElementById("mode");
const visitIdInput = document.getElementById("visit-id");
const visitDateInput = document.getElementById("visit-date");
const submitButton = document.getElementById("submit-button");
const cancelButton = document.getElementById("cancel-button");
const visitsBody = document.getElementById("visits-body");
const emptyState = document.getElementById("empty-state");
const serverMessage = document.getElementById("server-message");

async function loadVisits() {
    const response = await fetch("/api/sportsclub");
    const visits = await response.json();
    visitsBody.replaceChildren();

    visits.forEach((visit) => {
        const row = document.createElement("tr");

        const idCell = document.createElement("td");
        idCell.textContent = visit.visitId;

        const dateCell = document.createElement("td");
        dateCell.textContent = visit.visitDate;

        const actionsCell = document.createElement("td");
        const editButton = document.createElement("button");
        editButton.type = "button";
        editButton.textContent = "Змінити";
        editButton.addEventListener("click", () => startEdit(visit));

        const deleteButton = document.createElement("button");
        deleteButton.type = "button";
        deleteButton.textContent = "Видалити";
        deleteButton.className = "button-danger";
        deleteButton.addEventListener("click", () => deleteVisit(visit.visitId));

        actionsCell.append(editButton, deleteButton);
        row.append(idCell, dateCell, actionsCell);
        visitsBody.append(row);
    });

    emptyState.hidden = visits.length !== 0;
}

function startEdit(visit) {
    modeInput.value = "edit";
    visitIdInput.value = visit.visitId;
    visitIdInput.disabled = true;
    visitDateInput.value = visit.visitDate;
    submitButton.textContent = "Виправити";
    cancelButton.hidden = false;
    visitDateInput.focus();
}

function resetForm() {
    modeInput.value = "add";
    form.reset();
    visitIdInput.disabled = false;
    submitButton.textContent = "Додати";
    cancelButton.hidden = true;
}

function showMessage(response, payload) {
    serverMessage.textContent = payload.message || "";
    serverMessage.className = "server-message "
        + (response.ok ? "success" : "error");
}

async function deleteVisit(visitId) {
    const response = await fetch("/api/sportsclub/" + encodeURIComponent(visitId), {
        method: "DELETE"
    });
    const payload = await response.json();
    showMessage(response, payload);
    await loadVisits();
}

form.addEventListener("submit", async (event) => {
    event.preventDefault();
    const visitId = visitIdInput.value;
    const visitDate = visitDateInput.value;
    const isEdit = modeInput.value === "edit";

    const response = await fetch(
        isEdit
            ? "/api/sportsclub/" + encodeURIComponent(visitId)
            : "/api/sportsclub",
        {
            method: isEdit ? "PUT" : "POST",
            headers: {"Content-Type": "application/json"},
            body: isEdit
                ? JSON.stringify({visitDate})
                : JSON.stringify({visitId, visitDate})
        }
    );

    const payload = await response.json();
    showMessage(response, payload);
    if (response.ok) {
        resetForm();
    }
    await loadVisits();
});

cancelButton.addEventListener("click", resetForm);

loadVisits();
