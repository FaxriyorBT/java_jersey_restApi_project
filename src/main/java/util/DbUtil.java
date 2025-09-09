package util;

import jakarta.persistence.EntityManager;

public class DbUtil {
    public static EntityManager getEntityManager() {
        return DbConnection.getEntityManager();
    }
}
