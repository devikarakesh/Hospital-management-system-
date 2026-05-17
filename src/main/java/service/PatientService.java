package service;

import java.util.List;

import model.Patient;

public interface PatientService {
	
	void addPatient(Patient patient);
	
	Patient fetchPatient(int id);
	
	List<Patient> fetchAllPatient();
	
	void modifyPatient(Patient patient);
	
	void removePatient(int id);

}
