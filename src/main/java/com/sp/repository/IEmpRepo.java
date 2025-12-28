package com.sp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.sp.entity.Employee;

public interface IEmpRepo extends CrudRepository<Employee, Long> {
	// Finder Methods
	public List<Employee> findByEmpName(String empName); //isEqual
	public List<Employee> findByAddrs(String addrs); //isEqual
	public List<Employee> findBySalaryGreaterThan(Double salary); // >
	public List<Employee> findBySalaryBetween(Double min, Double max); // range
	
	// @Query methods
	@Query("FROM Employee e WHERE e.empName = :name")
    List<Employee> getEmployeesByName(@Param("name") String ename);
//	List<Employee> getEmployeesByName(String name); //Param Not Required As name is matching
	@Query(value = "SELECT * FROM employee WHERE emp_salary > ?", nativeQuery = true)
	List<Employee> getEmployeesWithHighSalary(Double salary);
	@Query("SELECT e.empName FROM Employee e")
    List<String> getAllEmployeeNames();
	@Modifying
    @Transactional
    @Query("UPDATE Employee e SET e.salary = :salary WHERE e.empId = :id")
    int updateEmployeeSalaryById(@Param("salary") Double salary,
                                 @Param("id") Long id);
	@Modifying
    @Transactional
    @Query("DELETE FROM Employee e WHERE e.empName = :name")
    int deleteEmployeeByName(@Param("name") String name);
}
