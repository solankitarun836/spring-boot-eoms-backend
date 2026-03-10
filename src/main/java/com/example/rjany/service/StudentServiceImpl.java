package com.example.rjany.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.rjany.model.Order;
import com.example.rjany.model.Student;
import com.example.rjany.repository.OrderRepository;
import com.example.rjany.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {
	
	@Autowired //inject repository dependency
	StudentRepository studentRepository;
	
	@Autowired //inject repository dependency
	OrderRepository orderRepository;
	
	@Override
	public Student saveStudent(Student student) {
		if (studentRepository.findByEmail(student.getEmail()).isPresent()) {
            throw new RuntimeException("Email already in use");
        }
		return studentRepository.save(student); //save student
	}
	

	@Override
	public Order saveOrder(Order order) {
		// TODO Auto-generated method stub
		return orderRepository.save(order);
	}
	
	public boolean login(String username, String password) {
        Optional<Student> userOpt = studentRepository.findByEmail(username);
        if (userOpt.isPresent()) {
            return true;
        }
        return false;
    }
	
	
	@Override
	public Order getOrdersById(Long id) {
		Optional<Order> order = orderRepository.findById(id);
		if(order.isPresent()) 
			{return order.get();}
		 throw new RuntimeException("No Records Found");
	}
	
	@Override
	public List<Order> getAllOrders() {
		// TODO Auto-generated method stub
		List<Order> orders = new ArrayList<Order>(); //create list of students variable
		orderRepository.findAll().forEach(order ->orders.add(order)); // keep each student in students list
		System.out.println("output---"+orders);
		return orders;
	}

	@Override
	public List<Student> getAllStudent() {
		List<Student> students = new ArrayList<Student>(); //create list of students variable
		studentRepository.findAll().forEach(student ->students.add(student)); // keep each student in students list
		return students;
	}
	
	@Override
	public Order updateOrder(Long id, Order order) {
		// TODO Auto-generated method stub
		
     Optional<Order> orderById = orderRepository.findById(id);
		
		if(orderById.isPresent()) { 
			Order updatedOrder = orderById.get();
		
			updatedOrder.setPrice(order.getPrice());
			updatedOrder.setProductName(order.getProductName());
			//updatedStudent.setPassword(null);
			updatedOrder.setQuantity(order.getQuantity());
			
			return orderRepository.save(updatedOrder);
		}
		return null;
	}

	
	@Override
	public Student updateStudent(Long id, Student student) {
		Optional<Student> studentById = studentRepository.findById(id);
		
		if(studentById.isPresent()) { 
			Student updatedStudent = studentById.get();
		
			updatedStudent.setId(student.getId());
			updatedStudent.setName(student.getName());
			//updatedStudent.setPassword(null);
			updatedStudent.setEmail(student.getEmail());
			
			return studentRepository.save(updatedStudent);
		}
		
		return null;
	}
	
	@Override
	public String deleteOrder(Long id) {
		// TODO Auto-generated method stub
		orderRepository.deleteById(id); //delete student by id
		return "id" + id + "is deleted successfully"; 
	}


	@Override
	public String deleteStudent(Long id) {
		studentRepository.deleteById(id); //delete student by id
		return "id" + id + "is deleted successfully"; 
	}


	

	

	

}
