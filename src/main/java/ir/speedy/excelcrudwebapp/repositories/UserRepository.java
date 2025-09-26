//package ir.speedy.excelcrudwebapp.repositories;
//
//import ir.speedy.excelcrudwebapp.models.User;
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.EntityManagerFactory;
//import jakarta.persistence.Persistence;
//
//import java.util.List;
//
//public class UserRepository {
//    private static final EntityManagerFactory emf =
//            Persistence.createEntityManagerFactory("myPU");
//
//    public void save(User user) {
//        EntityManager em = emf.createEntityManager();
//        try {
//            em.getTransaction().begin();
//            em.persist(user);
//            em.getTransaction().commit();
//        } finally {
//            em.close();
//        }
//    }
//
//    public void update(User user) {
//        EntityManager em = emf.createEntityManager();
//        try {
//            em.getTransaction().begin();
//            em.merge(user);
//            em.getTransaction().commit();
//        } finally {
//            em.close();
//        }
//    }
//
//    public void delete(String id) {
//        EntityManager em = emf.createEntityManager();
//        try {
//            em.getTransaction().begin();
//            User u = em.find(User.class, id);
//            if (u != null) {
//                em.remove(u);
//            }
//            em.getTransaction().commit();
//        } finally {
//            em.close();
//        }
//    }
//
//    public User findById(String id) {
//        EntityManager em = emf.createEntityManager();
//        try {
//            return em.find(User.class, id);
//        } finally {
//            em.close();
//        }
//    }
//
//    public List<User> findAll() {
//        EntityManager em = emf.createEntityManager();
//        try {
//            return em.createQuery("SELECT u FROM User u", User.class)
//                    .getResultList();
//        } finally {
//            em.close();
//        }
//    }
//}

