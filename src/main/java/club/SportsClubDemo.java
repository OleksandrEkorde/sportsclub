package club;

import club.infrastructure.WebServer;
import club.persistence.PersistenceModule;
import com.google.inject.Guice;
import com.google.inject.Injector;
import java.time.LocalDate;

public class SportsClubDemo {
    public static void main(String[] args) throws InterruptedException {
        Injector injector = Guice.createInjector(new PersistenceModule());
        AccessControlSystem accessControl = new AccessControlSystem();
        Membership membership = injector.getInstance(Membership.class);
        membership.initialize(
                "MS-001",
                LocalDate.now(),
                LocalDate.now().plusMonths(3),
                accessControl);
        membership.activate();

        sportsclubWebView view = new sportsclubWebView();
        sportsclubController controller = new sportsclubController(membership, view);
        WebServer webServer = injector.getInstance(WebServer.class);

        System.out.println("Вебсервер запускається на http://localhost:8080/");
        webServer.start(controller, 8080);
        Thread.currentThread().join();
    }
}
