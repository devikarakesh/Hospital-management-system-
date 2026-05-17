package service;

import java.util.List;

import dao.DoctorDAO;
import dao.DoctorDAOImpl;
import model.Doctor;

public class DoctorServiceImpl implements DoctorService {

	DoctorDAO dao= new DoctorDAOImpl();
	
	@Override
	public void addDoctor(Doctor doctor) {
		dao.saveDoctor(doctor);
		
	}

	@Override
	public List<Doctor> fetchAllDoctor() {
		return dao.getAllDoctors();
	}

}
