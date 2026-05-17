package User.example.student_restful_api.services;

import java.util.LinkedHashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import User.example.student_restful_api.entities.Student;
import User.example.student_restful_api.repositories.StudentRepository;

@Service
public class StudentServiceImp implements StudentService {
	
	
	@Autowired
	private StudentRepository studentRepository;
	

	@Override
	public Student addStudent(Student student) {
		return studentRepository.save(student);
	}

	@Override
	public Student updateStudent(Student student) {
		return studentRepository.save(student);
	}

	@Override
	public void deleteStudent(int id) {
		studentRepository.deleteById(id);
	}

	@Override
	public Set<Student> getAllStudents() {
		return new LinkedHashSet<Student>(studentRepository.findAll());
	}

	@Override
	public Student getStudentById(int id) {
		
		return studentRepository.getById(id);
	}	

}
