package mypack;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.stat.Statistics;

public class Main_1 {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();

        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory =
                cfg.buildSessionFactory();

        Statistics stats = factory.getStatistics();

        // Insert Product
        Session session = factory.openSession();

        Transaction tr = session.beginTransaction();

        Product p = new Product();

        p.setName("soap");
        p.setPrice(100);
        p.setQty(30);

        session.persist(p);

        tr.commit();

        int id = p.getId();

        session.close();

        // Clear cache for demonstration
        factory.getCache().evictEntityData(Product.class);
        stats.clear();

        // First Session
        Session session1 = factory.openSession();

        Product p1 = session1.find(Product.class, id);

        System.out.println(p1);

        session1.close();

        System.out.println("Cache Hit: " +
                stats.getSecondLevelCacheHitCount());

        // Second Session
        Session session2 = factory.openSession();

        Product p2 = session2.find(Product.class, id);

        System.out.println(p2);

        System.out.println("Cache Hit: " +
                stats.getSecondLevelCacheHitCount());

        // Same Session
        Product p3 = session2.find(Product.class, id);

        System.out.println(p3);

        System.out.println("Cache Hit: " +
                stats.getSecondLevelCacheHitCount());

        session2.close();

        factory.close();
    }
}