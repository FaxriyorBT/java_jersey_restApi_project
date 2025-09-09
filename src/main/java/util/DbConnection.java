package util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class DbConnection {
    private static final EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("conn");
    public static EntityManager getEntityManager() {
        return entityManagerFactory.createEntityManager();
    }
}
