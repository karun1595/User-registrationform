package com.registrationform.registrationform.repository;
import com.registrationform.registrationform.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student, Long> {

}
