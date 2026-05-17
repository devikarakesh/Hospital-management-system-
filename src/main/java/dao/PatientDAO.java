package dao;

import java.util.List;

import model.Patient;

public interface PatientDAO {
	
	void savePatient(Patient patient);
	Patient getPatientId(int id);
	List<Patient> getAllPatients();
	void updatePatient(Patient patient);
	void deletePatient(int id);
	

}
