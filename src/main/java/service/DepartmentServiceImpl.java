package service;

import dao.DepartmentDAO;
import dao.DepartmentDAOImpl;
import model.Department;

public class DepartmentServiceImpl implements DepartmentService {

	DepartmentDAO dao= new DepartmentDAOImpl();

	@Override
	public void addDepartment(Department department) {
		dao.saveDepartment(department);
		
	}
	
	

}
