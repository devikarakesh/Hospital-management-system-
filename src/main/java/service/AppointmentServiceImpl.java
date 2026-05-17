package service;

import java.util.List;

import dao.AppointmentDAO;
import dao.AppointmentDAOImpl;
import model.Appointment;

public class AppointmentServiceImpl implements AppointmentService {

	AppointmentDAO dao= new AppointmentDAOImpl();
	
	@Override
	public void addAppointment(Appointment appointment) {
		dao.saveAppointment(appointment);
		
	}

	@Override
	public List<Appointment> fetchAllAppointment() {
		 return dao.getAllAppointments();
	}
	

}
