package tn.essat.dao;
 
import java.util.List;
 
import javax.swing.GroupLayout.Group;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.query.Query;
import org.hibernate.service.ServiceRegistry;
 

 
import tn.essat.model.Etudiant;
import tn.essat.model.Groupe;
 
public class GestionImp implements IGestion {
	Session session;
public GestionImp () {
	ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
	Metadata metadata =  new MetadataSources(serviceRegistry).getMetadataBuilder().build();
	SessionFactory sessionFactory=metadata.getSessionFactoryBuilder().build();	
	session=sessionFactory.openSession();
	
}
 
 
 
 
 
	@Override
	public List<Groupe> getAllGpes() {
		Query<Groupe> req= session.createQuery("select g from Groupe g");
		return req.getResultList();
	}
 
	@Override
	public void addGroupe(Groupe gp) {
		session.getTransaction().begin();
		session.save(gp);
		session.getTransaction().commit();
		
		
	}
 
	@Override
	public Groupe getGroupeById(int id) {
		Groupe g = session.find(Groupe.class, id);
		return g;
	
		
	}
 
	@Override
	public List<Etudiant> getAllEtdsByGpe(int id) {
		Query<Etudiant> req= session.createQuery("select e from Etudiant e where e.gpe.id=?");
		req.setParameter(1, id);
		
		return req.getResultList();
	}
 
	@Override
	public void addEtudiant(Etudiant etd) {
	session.getTransaction().begin();
	session.save(etd);
	session.getTransaction().commit();
		
	}
 
}
 