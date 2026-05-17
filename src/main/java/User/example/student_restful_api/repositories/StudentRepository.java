package User.example.student_restful_api.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import User.example.student_restful_api.entities.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
	
}
