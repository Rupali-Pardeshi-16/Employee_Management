package com.employee.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.entity.Employee;
import com.employee.repository.EmployeeRepository;

@Service
public class EmployeeService {
	@Autowired
	private EmployeeRepository repository;

	public List<Employee> getAllEmployees() {
		return repository.findAll();
	}

	public Employee getEmployeeById(Long id) {
		return repository.findById(id).orElse(null);
	}

	public Employee saveEmployee(Employee emp) {
		return repository.save(emp);
	}

	public void deleteEmployee(Long id) {
		repository.deleteById(id);
	}

	public Employee updateEmployeeDetails(Long id, Employee employeeDetails) {

		Employee employee = repository.findById(id)
				.orElseThrow(() -> new RuntimeException("Employee not found with id " + id));

		employee.setName(employeeDetails.getName());
		employee.setDepartment(employeeDetails.getDepartment());
		employee.setEmail(employeeDetails.getEmail());
		employee.setSalary(employeeDetails.getSalary());

		return repository.save(employee);

	}
	
//	Employee employee = repository.findById(id).orElse(null);
//	
//	if(employee!=null) {
//		employee.setName(employeeDetails.getName());
//		employee.setDepartment(employeeDetails.getDepartment());
//		employee.setEmail(employeeDetails.getEmail());
//		employee.setSalary(employeeDetails.getSalary());
//		return repository.save(employee);
//	}else {
//		return null;
//	}
	
}
