package dao;

import java.util.List;

import model.Appointment;

public interface AppointmentDAO {
	
	void saveAppointment(Appointment appointment);
	
	List<Appointment> getAllAppointments();
	

}
