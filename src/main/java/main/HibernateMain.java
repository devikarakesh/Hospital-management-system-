package main;

import java.util.ArrayList;
import java.util.List;

import dao.AppointmentDAOImpl;
import model.Address;
import model.Appointment;
import model.Department;
import model.Doctor;
import model.Patient;
import service.DepartmentService;
import service.DepartmentServiceImpl;
import service.PatientService;
import service.PatientServiceImpl;

public class HibernateMain {
	public static void main(String[] args) {
		
		//services
		PatientService patientservice= new PatientServiceImpl();
		DepartmentService departmentService=new DepartmentServiceImpl();
		
		// create deprtment
		

		Department department = new Department();
		department.setDepName("cardiology");
		
	    //save dept
		departmentService.addDepartment(department);
	    
		System.out.println("dept saved!");
	
		Address address=new Address();
		address.setCity("kochi");
		address.setState("kerala");
		address.setPincode("987512");
		
		Patient patient =new Patient();
		patient.setPatientName("abcc");
		patient.setAge(20);
		patient.setAddress(address);
		
	
		Doctor doctor= new Doctor();
		doctor.setDoctorName("dev");
		doctor.setSpecialization("heart");
		doctor.setDepartment(department);
		
		Appointment appointment=new Appointment();
		appointment.setAppointment_date("26-04-2020");
		appointment.setDoctor(doctor);
		appointment.setPatient(patient);
		
		// dept -> doctors
		
		List<Doctor> doctorsList= new ArrayList<>();
		doctorsList.add(doctor);
		department.setDoctors(doctorsList);
		
		
		// patient -> appointemnt
		
		List<Appointment> patientAppointments= new ArrayList<>();
		patientAppointments.add(appointment);
		patient.setAppointments(patientAppointments);
		
		
		// doctor -> appointment
		
		List<Appointment> doctorAppointments= new ArrayList<>();
		doctorAppointments.add(appointment);
		doctor.setAppointment(doctorAppointments);
		
		
		//save operation
		patientservice.addPatient(patient);
		
		System.out.println("patient saved successfully");
		
		
		// fetch operation
		Patient fetchedPatient=patientservice.fetchPatient(patient.getPatientId());
		
		// null check 
		
		if(fetchedPatient!=null) {
		    System.out.println("\n fetched patient details:");
		    
		    System.out.println("patient id:"+fetchedPatient.getPatientId());
		    System.out.println("patient name:"+fetchedPatient.getPatientName());
		    System.out.println("patient age:"+fetchedPatient.getAge());
		    
		    if(fetchedPatient.getAddress()!= null) {
		        System.out.println("city:"+fetchedPatient.getAddress().getCity());    
		        System.out.println("state:"+fetchedPatient.getAddress().getState());    
		        System.out.println("pincode:"+fetchedPatient.getAddress().getPincode());    
		    }
		    
		    if(fetchedPatient.getAppointments()!= null) {
		        for(Appointment app:fetchedPatient.getAppointments()) {    
		            System.out.println("appointment details:");    
		            System.out.println("Appointment date:"+app.getAppointment_date());    
		            
		            if(app.getDoctor().getDepartment()!=null) {
		                System.out.println("dept:"+app.getDoctor().getDepartment().getDepName());
		            }
		        }
		    }

		    // ✅ UPDATE inside IF
		    fetchedPatient.setAge(28);
		    patientservice.modifyPatient(fetchedPatient);
		    
		    System.out.println("\n patient updated successfully");

		    // ✅ DELETE inside IF
//		    patientservice.removePatient(fetchedPatient.getPatientId());

		} else {
		    System.out.println("patient not found");
		}
		
		
	}

}
