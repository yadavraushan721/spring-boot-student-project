package com.hcl.spring_project_one.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hcl.spring_project_one.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

//	//JPQL: 
	@Query("SELECT s FROM Student s WHERE s.name = :name")
	List<Student> findByNameJPQL(@Param("name") String name);

	//LIKE search
	@Query("SELECT s FROM Student s WHERE s.name LIKE %:name%")
	List<Student> searchByNameJPQL(@Param("name") String name);
	
	//Native Query (age > value)
	@Query(value="SELECT * FROM student WHERE age > :age", nativeQuery = true)
	List<Student> findByAgeNative(@Param("age") int age);
}