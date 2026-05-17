package User.example.student_restful_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import User.example.student_restful_api.entities.Student;
import User.example.student_restful_api.services.StudentServiceImp;

@RestController
@RequestMapping("/student")
public class StudentController {
	
	@Autowired
	private StudentServiceImp studentServiceImp;
	
	
	@PostMapping("/add")
	public ResponseEntity<?>create(@RequestBody Student student){
		return ResponseEntity.ok(studentServiceImp.addStudent(student));
	}
	
	@PutMapping("/update")
	public ResponseEntity<?>update(@RequestBody Student student){
		return ResponseEntity.ok(studentServiceImp.updateStudent(student));
	}
	
	@DeleteMapping("/delete/{id}")
	public void deleteStudent(@PathVariable("id") int id) {
		studentServiceImp.deleteStudent(id);
	}
	
	@GetMapping("/getAll")
	public ResponseEntity<?>getAll(){
		return ResponseEntity.ok(studentServiceImp.getAllStudents());
	}
	
	@GetMapping("getById/{id}")
	public Student getById(@PathVariable("id") int id) {
		return studentServiceImp.getStudentById(id);
	}
	
}
