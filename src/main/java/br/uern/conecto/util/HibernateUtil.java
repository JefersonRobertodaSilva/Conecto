package br.uern.conecto.util;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public final class HibernateUtil {

    private static final EntityManagerFactory EMF =
            Persistence.createEntityManagerFactory("ConectoPU");

    private HibernateUtil() {
    }

    public static EntityManagerFactory getEMF() {
        return EMF;
    }

    public static void shutdown() {
        if (EMF != null && EMF.isOpen()) {
            EMF.close();
        }
    }
}
