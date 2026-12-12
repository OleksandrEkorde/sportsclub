package club.persistence;

import com.google.inject.AbstractModule;
import com.google.inject.Scopes;
import club.infrastructure.JavalinWebServer;
import club.infrastructure.WebServer;

public class PersistenceModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(VisitPersistenceService.class).to(SqliteVisitPersistenceService.class);
        bind(SqliteVisitPersistenceService.class).in(Scopes.SINGLETON);
        bind(WebServer.class).to(JavalinWebServer.class).in(Scopes.SINGLETON);
    }
}
