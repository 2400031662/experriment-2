package com.klu.exp_2;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.criterion.Restrictions;

import com.klu.exp_2.protect;

public class App {
  public static void main(String[] args) {
    System.out.println("Hello World!");
    StandardServiceRegistry ssr = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
    Metadata md = new MetadataSources(ssr).getMetadataBuilder().build();
    
    SessionFactory sf = md.getSessionFactoryBuilder().build();
    Session s = sf.openSession();
    Transaction t;
    
    protect p1 = new protect();
    p1.setName("laptop");
    p1.setDescription("Dell i5");
    p1.setPrice(700000.00);
    p1.setQuantity(10);
    
    t = s.beginTransaction();
    s.save(p1);
    t.commit();
    //HQL
    t = s.beginTransaction();
    System.out.println("Inserted Successfully");
    protect p2 = s.find(protect.class, p1.getId()); 
    p2.setName("name2");
    s.update(p2);
    s.delete(p2);
    t.commit();
   
    System.out.println("CRUD Successfully");
    
  //HCQL
    Criteria c = s.createCriteria(protect.class);
    c.add(Restrictions.gt("id", 1));
    List<protect> employees = c.list();
    System.out.println(employees);
    
    
  //JPQL
    employees = s.createQuery(
    	    "from protect p where p.id > 1", 
    	    protect.class
    	).getResultList();

    	for (protect emp : employees) {
    	    System.out.println(emp);
    	}

    
    //Native SQL
    	employees = s.createNativeQuery(
    		    "select * from protect where id > 1", 
    		    protect.class
    		).getResultList();

    		for (protect emp : employees) {
    		    System.out.println(emp);
    		}


  }
}