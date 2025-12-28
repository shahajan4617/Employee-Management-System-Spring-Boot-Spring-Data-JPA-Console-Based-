package com.sp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sp.entity.Employee;
import com.sp.repository.IEmpRepo;

@Service
public class EmpServiceImpl implements IEmpMgmtService {
	@Autowired
	private IEmpRepo empRepo;
	
	@Override
	public String insertEmployee(Employee emp) {
		long id = empRepo.save(emp).getEmpId();
		return "A Employee is saved with ID No."+id;
	}
	@Override
	public Iterable<Employee> getAllEmployees() {
		Iterable<Employee> empList = empRepo.findAll();
		return empList;
	}
	@Override
	public Optional<Employee> findEmployeeById(Long id) {
		Optional<Employee> emp = empRepo.findById(id);
		return emp;
	}
	@Override
	public String deleteEmployeeById(Long id) {
		boolean flag = empRepo.existsById(id);
		if(flag) {
			empRepo.deleteById(id);
			return "Employee Removed from DB Successfully";
		}else {
			return "Empolyee Not Found With ID: "+id;
		}
	}
	@Override
	public String insertMultipleEmployees(List<Employee> employees) {
		empRepo.saveAll(employees);
		List<Long> list = new ArrayList<Long>();
		employees.forEach(p -> {
			list.add(p.getEmpId());
		});
		return list.size()+" Number of Empolyee is Saved";
	}
	@Override
	public long getEmployeeCount() {
		long count = empRepo.count();
		return count;
	}
	@Override
	public List<Employee> findByEmpName(String empName) {
		return empRepo.findByEmpName(empName);
	}
	@Override
	public List<Employee> findByAddrs(String addrs) {
		return empRepo.findByAddrs(addrs);
	}
	@Override
	public List<Employee> findBySalaryGreaterThan(Double salary) {
		// TODO Auto-generated method stub
		return empRepo.findBySalaryGreaterThan(salary);
	}
	@Override
	public List<Employee> findBySalaryBetween(Double min, Double max) {
		// TODO Auto-generated method stub
		return empRepo.findBySalaryBetween(min, max);
	}
	@Override
	public List<Employee> fetchEmployeesByName(String name) {
		// TODO Auto-generated method stub
		return empRepo.getEmployeesByName(name);
	}
	@Override
	public List<Employee> fetchEmployeesBySalaryGreaterThan(Double salary) {
		// TODO Auto-generated method stub
		return empRepo.findBySalaryGreaterThan(salary);
	}
	@Override
	public List<String> fetchAllEmployeeNames() {
		// TODO Auto-generated method stub
		return empRepo.getAllEmployeeNames();
	}
	@Override
    public int updateSalaryById(Long id, Double salary) {
        return empRepo.updateEmployeeSalaryById(salary, id);
    }
	@Override
    public int deleteEmployeeByName(String name) {
        return empRepo.deleteEmployeeByName(name);
    }
}
