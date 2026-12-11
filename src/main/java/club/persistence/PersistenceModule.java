package club.persistence;

import com.google.inject.AbstractModule;

public class PersistenceModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(VisitPersistenceService.class).to(SqliteVisitPersistenceService.class);
    }
}
