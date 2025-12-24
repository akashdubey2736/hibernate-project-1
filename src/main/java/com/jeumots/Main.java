package com.jeumots;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import jakarta.persistence.Query;

public class Main {

	public static void main(String[] args) {
		

		Configuration cfg=new Configuration();
		cfg.addAnnotatedClass(com.jeumots.Student.class)
		.addAnnotatedClass(com.jeumots.Laptop.class)
		.addAnnotatedClass(com.jeumots.Course.class);
		cfg.configure();
		SessionFactory sf=cfg.buildSessionFactory();
		Session session=sf.openSession();

		Transaction trx=session.beginTransaction();
		Laptop l1= new Laptop();
		l1.setLaptopId(1);
		l1.setLaptopBrand("Mac");
		
		Course c1= new Course();
		c1.setCourseId(1000);
		c1.setCourseName("Science");
		
		Course c2= new Course();
		c2.setCourseId(2000);
		c2.setCourseName("Arts");
		
		Student s1 = new Student();
		s1.setRollNo(101);
		s1.setAge(18);
		s1.setGroupColor(Group.ORANGE);
		s1.setLaptop(l1);
		s1.setMarks(60);
		s1.setsName("David");
		
		s1.setCourses(List.of(c1,c2));	
		
		c1.setStudent(s1);
		c2.setStudent(s1);

		session.persist(l1);
		session.persist(c1);
		session.persist(c2);
		session.persist(s1);
		
		trx.commit();
		
		Student s2= session.get(Student.class, 101);
		System.out.println("Returned Data is :"+s2);
		
		s1.setAge(20);
		Transaction trx1=session.beginTransaction();
		session.merge(s1);
		trx1.commit();
		
		
		Query query= session.createQuery("from Course where courseId=?1",Course.class);
		query.setParameter(1, 1000);
		System.out.println("Output based on Query is "+ query.getResultList());
		
//		Transaction trx2=session.beginTransaction();
//		session.remove(s);
//		trx2.commit();
		
		sf.close();
		
	}

}
