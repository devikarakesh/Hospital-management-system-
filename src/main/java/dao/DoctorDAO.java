package dao;

import java.util.List;

import model.Doctor;

public interface DoctorDAO {
	void saveDoctor(Doctor doctor);
	
	Doctor getDoctorById(int id);
	
	List<Doctor>getAllDoctors();
	
	void updateDoctor(Doctor doctor);
	
	void deleteDoctor(int id);
	
	

}
