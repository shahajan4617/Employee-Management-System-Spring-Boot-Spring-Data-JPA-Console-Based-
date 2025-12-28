package com.sp.service;

import java.util.List;
import java.util.Optional;

import com.sp.entity.Employee;

public interface IEmpMgmtService {
	public String insertEmployee(Employee emp);
	public Iterable<Employee> getAllEmployees();
	public Optional<Employee> findEmployeeById(Long id);
	public String deleteEmployeeById(Long id);
	public String insertMultipleEmployees(List<Employee> employees);
	public long getEmployeeCount();
	//Finder Methods
	public List<Employee> findByEmpName(String empName);
	public List<Employee> findByAddrs(String addrs);
	public List<Employee> findBySalaryGreaterThan(Double salary);
	public List<Employee> findBySalaryBetween(Double min, Double max);
	//Query Methods
	List<Employee> fetchEmployeesByName(String name);
	List<Employee> fetchEmployeesBySalaryGreaterThan(Double salary);
	List<String> fetchAllEmployeeNames();
	int updateSalaryById(Long id, Double salary);
	int deleteEmployeeByName(String name);
}
