package dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import model.Department;
import util.HibernateUtil;

public class DepartmentDAOImpl implements DepartmentDAO {

	@Override
	public void saveDepartment(Department department) {
		Session session=HibernateUtil.getSessionFactory().openSession();
		Transaction tx= session.beginTransaction();
		session.save(department);
		tx.commit();
		session.close();
		
		
	}

}
