package service;

import java.util.List;

import model.Appointment;


public interface AppointmentService {
	
    void addAppointment(Appointment appointment);
	
	List<Appointment>  fetchAllAppointment();

}
