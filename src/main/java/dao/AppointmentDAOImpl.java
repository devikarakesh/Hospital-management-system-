package dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import model.Appointment;
import model.Patient;
import util.HibernateUtil;

public class AppointmentDAOImpl implements AppointmentDAO {

	@Override
	public void saveAppointment(Appointment appointment) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction tx=session.beginTransaction();
		
		session.save(appointment);
		tx.commit();
		session.close();
		
	}

	@Override
	public List<Appointment> getAllAppointments() {

		Session session=HibernateUtil.getSessionFactory().openSession();
		List<Appointment> list=(List<Appointment>) session.createQuery("from Appointment",Appointment.class);
		session.close();
		return list;
	}

}
