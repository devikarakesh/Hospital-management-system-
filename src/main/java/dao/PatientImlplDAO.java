package dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import model.Patient;
import util.HibernateUtil;

public class PatientImlplDAO implements PatientDAO {

	@Override
	public void savePatient(Patient patient) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction tx=session.beginTransaction();
		
		session.save(patient);
		tx.commit();
		session.close();
		
	}

	@Override
	public Patient getPatientId(int id) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Patient patient= session.get(Patient.class, id);
		session.close();
		return patient;
	}

	@Override
	public List<Patient> getAllPatients() {
		Session session=HibernateUtil.getSessionFactory().openSession();
		List<Patient> list=(List<Patient>) session.createQuery("from Patient",Patient.class);
		session.close();
		return list;
		
	}

	@Override
	public void updatePatient(Patient patient) {
		Session session=HibernateUtil.getSessionFactory().openSession();
	Transaction tx=session.beginTransaction();
		
		session.update(patient);
		tx.commit();
		session.close();
	}

	@Override
	public void deletePatient(int id ) {
		Session session=HibernateUtil.getSessionFactory().openSession();
	Transaction tx=session.beginTransaction();
		
		Patient patient = session.get(Patient.class,id);
		
		if(patient!=null) {
			session.delete(patient);
		}
		tx.commit();
		session.close();
	}


}
