package com.sp.runners;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.sp.controller.EmpController;

@Component
public class ConsoleApplicationRunner implements CommandLineRunner {
	@Autowired
	private EmpController empCon;
	@Override
	public void run(String... args) throws Exception {
		try(Scanner sc = new Scanner(System.in)) {
			System.out.println("==========================Employee Management Application==========================");
			System.out.println("Option 1: Insert a new employee.\r\n"
					+ "Option 2: Retrieve all employees.\r\n"
					+ "Option 3: Find an employee by its ID.\r\n"
					+ "Option 4: Delete an employee by its ID.\r\n"
					+ "Option 5: Insert multiple employees.\r\n"
					+ "Option 6: Display total number of employees.\r\n"
					+ "Option 7: Find an empolyee by its Name.\r\n"
					+ "Option 8: Find an empolyee by its Address.\r\n"
					+ "Option 9: Find empolyees by Salary whose salary is Greater than by given Salary.\r\n"
					+ "Option 10: Find empolyees within The Given Salary Range.\r\n"
					+ "Option 11: Find an empolyee by its Name(@Query methods).\r\n"
					+ "Option 12: Find empolyees by Salary whose salary is Greater than by given Salary(@Query methods).\r\n"
					+ "Option 13: Retrieve all employees(@Query).\r\n"
					+ "Option 14: Update Employee Salary by ID (@Query).\r\n"
					+ "Option 15: Delete Employee by Name (@Query).\r\n"
					+ "Option 16: Exit the application.");
			System.out.println("Enter a Option to Perform Any Operation From Above: ");
			int opt = sc.nextInt();
			switch (opt) {
			case 1: {
				System.out.println(empCon.insertEmp());
				break;
			}
			case 2:
				empCon.retrieveAllEmployees();
				break;
			case 3:
				empCon.findEmpById();
				break;
			case 4:
				empCon.removeEmpById();
				break;
			case 5:
				empCon.insertMultipleEmp();
				break;
			case 6:
				empCon.getEmployeeCount();
				break;
			case 7:
				empCon.getEmployeeByName();
				break;
			case 8:
				empCon.findByAddress();
				break;
			case 9:
				empCon.findBySalaryGreaterThan();
				break;
			case 10:
				empCon.findBySalaryBetween();
				break;
			case 11:
				empCon.findEmployeesByNameUsingQuery();
				break;
			case 12:
				empCon.findBySalaryGreaterThanQuery();
				break;
			case 13:
				empCon.showAllEmployeeNames();
				break;
			case 14:
				empCon.updateEmployeeSalary();
				break;
			case 15:
				empCon.deleteEmployeeByName();
				break;
			case 16:
				System.exit(0);
			default:
				System.out.println("The Number is Invalid");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
