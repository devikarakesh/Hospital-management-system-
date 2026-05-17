package service;

import java.util.List;


import model.Doctor;


public interface DoctorService {
   
	void addDoctor(Doctor doctor);
	
	List<Doctor>  fetchAllDoctor();
	
	
	
	
	

}
