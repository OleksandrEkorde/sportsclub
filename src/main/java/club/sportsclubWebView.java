package club;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class sportsclubWebView {
    public record WebResponse(int status, Object data) {
    }

    public WebResponse read(Membership.OperationResult result) {
        return new WebResponse(200, toVisitData(result.visits()));
    }

    public WebResponse add(Membership.OperationResult result) {
        return toMutationResponse(result, 201);
    }

    public WebResponse update(Membership.OperationResult result) {
        return toMutationResponse(result, 200);
    }

    public WebResponse delete(Membership.OperationResult result) {
        return toMutationResponse(result, 200);
    }

    public WebResponse validationFailure(String message) {
        return new WebResponse(400, Map.of("message", message));
    }

    private WebResponse toMutationResponse(Membership.OperationResult result, int successStatus) {
        if (result.success()) {
            return new WebResponse(successStatus, Map.of("message", result.message()));
        }
        int status = switch (result.failure()) {
            case INVALID_DATA -> 400;
            case NOT_FOUND -> 404;
            case CHANGE_FORBIDDEN -> 409;
            case NONE -> 400;
        };
        return new WebResponse(status, Map.of("message", result.message()));
    }

    private List<Map<String, String>> toVisitData(List<Visit> visits) {
        return visits.stream().map(visit -> {
            Map<String, String> data = new LinkedHashMap<>();
            data.put("visitId", visit.getVisitId());
            data.put("visitDate", visit.getVisitDate().toString());
            return data;
        }).toList();
    }
}
