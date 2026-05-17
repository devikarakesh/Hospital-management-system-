package service;

import java.util.List;

import dao.PatientDAO;
import dao.PatientImlplDAO;
import model.Patient;

public class PatientServiceImpl implements PatientService {

	PatientDAO dao= new PatientImlplDAO();
	
	@Override
	public void addPatient(Patient patient) {
		dao.savePatient(patient);
		
	}

	@Override
	public Patient fetchPatient(int id) {
		return dao.getPatientId(id);
	}

	@Override
	public List<Patient> fetchAllPatient() {
		
		return dao.getAllPatients();
	}

	@Override
	public void modifyPatient(Patient patient) {
		 dao.updatePatient(patient);
		
	}

	@Override
	public void removePatient(int id) {
		dao.deletePatient(id);
		
	}

}
