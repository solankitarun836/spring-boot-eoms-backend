package com.example.rjany.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.rjany.model.Order;
import com.example.rjany.model.Student;

import com.example.rjany.service.StudentService;
import com.invenza.eoms.util.JwtUtil;
import com.invenza.eoms.util.UserResponse;

@RestController
public class StudentController {
	
	@Autowired
	StudentService studentService;
	
	private final JwtUtil util;
	
	
	public StudentController(JwtUtil util) {
		super();
		this.util = util;
	}

	@PostMapping("/student")
	public Student saveStudent(@RequestBody Student student) {
		
		return studentService.saveStudent(student);
	}
	
	
	  @PostMapping("/login")
	    public ResponseEntity<UserResponse> login(@RequestBody Student request) {
	        boolean success = studentService.login(request.getEmail(), request.getPassword());
	        String token =util.generateToken(request.getEmail());
	       // return success ? ResponseEntity.ok("Login successful") : ResponseEntity.ok("Invalid credentials");
	        System.out.println("Token----"+token);
	        if(success) {
	        return ResponseEntity.ok(new UserResponse(token,"Token generated successfully!"));
	        }else {
	        	  return ResponseEntity.ok(new UserResponse("Error","Invalid Credentials!"));
	        }
	     

	    }
	  
	  @PostMapping("/order")
		public Order saveOrder(@RequestBody Order order) {
			
			return studentService.saveOrder(order);
		}
	
	@GetMapping("/order/{id}")
	public Order getOrder(@PathVariable("id") Long id) {
		return studentService.getOrdersById(id);
	}
	
	@GetMapping("/orders")
	public List<Order> getAllOrders(){
	 	return studentService.getAllOrders();
	}
	

	@PutMapping("/order/{id}")
	public Order updateOrder(@PathVariable("id") Long id, @RequestBody Order order) {
		return studentService.updateOrder(id, order);
	}
	
	@DeleteMapping("/order/{id}")
	public String deleteOrder(@PathVariable("id") Long id) {
		return studentService.deleteOrder(id);
	}
	
	@PutMapping("/student/{id}")
	public Student updateStudent(@PathVariable("id") Long id, @RequestBody Student student) {
		return studentService.updateStudent(id, student);
	}
	
	@DeleteMapping("/student/{id}")
	public String deleteStudent(@PathVariable("id") Long id) {
		return studentService.deleteStudent(id);
	}
	
	
	@GetMapping("/student")
	public List<Student> getAllStudent(){
	 	return studentService.getAllStudent();
	}
	
	

}
