package club.infrastructure;

import club.sportsclubController;

public interface WebServer {
    void start(sportsclubController controller, int port);
}
