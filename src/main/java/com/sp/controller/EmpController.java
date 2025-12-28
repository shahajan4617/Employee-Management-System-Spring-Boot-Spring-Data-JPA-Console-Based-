package com.sp.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.sp.entity.Employee;
import com.sp.service.IEmpMgmtService;

@Controller
public class EmpController {
	@Autowired
	private IEmpMgmtService empService;
	
	Scanner sc = new Scanner(System.in);
	public String insertEmp() {
		System.out.println("Enter Employee Name: ");
		String empName = sc.nextLine();
		System.out.println("Enter Employee Address: ");
		String addrs = sc.nextLine();
		System.out.println("Enter Employee Salary: ");
		double empSal = sc.nextDouble();
		Employee emp = new Employee(empName, addrs, empSal);
		return empService.insertEmployee(emp);
	}
	public void retrieveAllEmployees() {
		empService.getAllEmployees().forEach(p -> System.out.println(p));
	}
	public void findEmpById() {
		System.out.println("Enter Emp ID: ");
		long id = sc.nextLong();
		Optional<Employee> emp = empService.findEmployeeById(id);
		if(emp.isPresent()) {
			System.out.println("Employee Details: "+emp.get());
		}else {
			System.out.println("Employee is not available With ID: "+id);
		}
	}
	public void removeEmpById() {
		System.out.println("Enter Emp ID: ");
		long id = sc.nextLong();
		System.out.println(empService.deleteEmployeeById(id));
	}
	public void insertMultipleEmp() {
		System.out.println("Enter Number Of employees u want to insert: ");
		int empNo = sc.nextInt();
		sc.nextLine();
		List<Employee> employees = new ArrayList<Employee>();
		for(int i = 1; i <= empNo; i++) {
			System.out.println("Enter Deatils for Emp No: "+i);
			System.out.println("Enter Employee Name: ");
			String empName = sc.nextLine();
			System.out.println("Enter Employee Address: ");
			String addrs = sc.nextLine();
			System.out.println("Enter Employee Salary: ");
			double empSal = sc.nextDouble();
			sc.nextLine();
			Employee emp = new Employee(empName, addrs, empSal);
			employees.add(emp);
		}
		System.out.println(empService.insertMultipleEmployees(employees));
	}
	public void getEmployeeCount() {
		System.out.println("Total Empolyee: "+empService.getEmployeeCount());
	}
	
	//Finder methods
	public void getEmployeeByName() {
		System.out.println("Enter A Empolyee Name: ");
		String name = sc.nextLine();
		List<Employee> list = empService.findByEmpName(name);
		if(list.isEmpty()) {
			System.out.println("No Empolyee Found with the Name: "+name);
		}else {
			list.forEach(System.out::println);
		}
	}
	public void findByAddress(){
		System.out.println("Enter Empolyee Address: ");
		String addrs = sc.nextLine();
		List<Employee> list = empService.findByAddrs(addrs);
		if(list.isEmpty()) {
			System.out.println("No Empolyee Found with the Address: "+addrs);
		}else {
			list.forEach(System.out::println);
		}
	}
	public void findBySalaryGreaterThan(){
		System.out.println("Enter a Salary: ");
		double salary = sc.nextDouble();
		List<Employee> list = empService.findBySalaryGreaterThan(salary);
		if(list.isEmpty()) {
			System.out.println("No Empolyee Found with the Salary Greater Than: "+salary);
		}else {
			list.forEach(System.out::println);
		}
	}
	public void findBySalaryBetween() {
		System.out.println("Enter Minimum Salary: ");
		double min = sc.nextDouble();
		System.out.println("Enter Maximum Salary: ");
		double max = sc.nextDouble();
		List<Employee> list = empService.findBySalaryBetween(min, max);
		if(list.isEmpty()) {
			System.out.println("No Empolyee Found in Between "+min+" From "+max+" Salary Range");
		}else {
			list.forEach(System.out::println);
		}
	}
	
	//Query Methods
	public void findEmployeesByNameUsingQuery() {
	    System.out.print("Enter Employee Name: ");
	    String name = sc.next();
	    List<Employee> list = empService.fetchEmployeesByName(name);
	    list.forEach(System.out::println);
	}
	public void findBySalaryGreaterThanQuery(){
		System.out.println("Enter a Salary: ");
		double salary = sc.nextDouble();
		List<Employee> list = empService.fetchEmployeesBySalaryGreaterThan(salary);
		if(list.isEmpty()) {
			System.out.println("No Empolyee Found with the Salary Greater Than: "+salary);
		}else {
			list.forEach(System.out::println);
		}
	}
	public void showAllEmployeeNames() {
	    empService.fetchAllEmployeeNames()
	              .forEach(System.out::println);
	}
	public void updateEmployeeSalary() {
	    System.out.print("Enter Employee ID: ");
	    Long id = sc.nextLong();
	    System.out.print("Enter New Salary: ");
	    Double salary = sc.nextDouble();
	    int count = empService.updateSalaryById(id, salary);
	    if (count > 0)
	        System.out.println("Salary updated successfully");
	    else
	        System.out.println("Employee not found");
	}
	public void deleteEmployeeByName() {
	    System.out.print("Enter Employee Name: ");
	    String name = sc.next();
	    int count = empService.deleteEmployeeByName(name);
	    if (count > 0)
	        System.out.println("Employee deleted successfully");
	    else
	        System.out.println("Employee not found");
	}
}
