package dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import model.Doctor;
import model.Patient;
import util.HibernateUtil;

public class DoctorDAOImpl implements DoctorDAO {

	@Override
	public void saveDoctor(Doctor doctor) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction tx=session.beginTransaction();
		
		session.save(doctor);
		tx.commit();
		session.close();
		
	}

	@Override
	public Doctor getDoctorById(int id) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Doctor doctor= session.get(Doctor.class, id);
		session.close();
		return doctor;
	}

	@Override
	public List<Doctor> getAllDoctors() {
		Session session=HibernateUtil.getSessionFactory().openSession();
		List<Doctor> list=(List<Doctor>) session.createQuery("from Doctor",Doctor.class);
		session.close();
		return list;
		
	}

	@Override
	public void updateDoctor(Doctor doctor) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction tx=session.beginTransaction();
			
			session.update(doctor);
			tx.commit();
			session.close();
		
	}

	@Override
	public void deleteDoctor(int id) {
		
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction tx=session.beginTransaction();
			
			Doctor doctor = session.get(Doctor.class,id);
			
			if(doctor!=null) {
				session.delete(doctor);
			}
			tx.commit();
			session.close();
		}
	}


