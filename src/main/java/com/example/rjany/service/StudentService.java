package com.example.rjany.service;

import java.util.List;

import com.example.rjany.model.Order;
import com.example.rjany.model.Student;

public interface StudentService {
	
	List<Student> getAllStudent();
	Order getOrdersById(Long id);
	Student saveStudent(Student student);
	String deleteStudent(Long id);
	Student updateStudent(Long id, Student student);
	boolean login(String string, String string2);
	
	Order saveOrder(Order order);
	
	List<Order> getAllOrders();
	Order updateOrder(Long id, Order order);
	String deleteOrder(Long id);
	
	
}
