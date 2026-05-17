package User.example.student_restful_api.services;

import java.util.Set;

import User.example.student_restful_api.entities.Student;

public interface StudentService {
	
	public Student addStudent(Student student);
	public Student updateStudent(Student student);
	public void deleteStudent(int id);
	public Set<Student>getAllStudents();
	public Student getStudentById(int id);

}
