package com.hcl.spring_project_one.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.hcl.spring_project_one.dto.StudentRequestDTO;
import com.hcl.spring_project_one.dto.StudentResponseDTO;
import com.hcl.spring_project_one.exception.StudentNotFoundException;
import com.hcl.spring_project_one.mapper.StudentMapper;
import com.hcl.spring_project_one.model.Student;
import com.hcl.spring_project_one.repository.StudentRepository;

@Service
public class StudentService {
	
	private final StudentRepository repo;
	@Autowired
	public StudentService(StudentRepository repo) {
	    this.repo = repo;
	}

	/**CREATE
	 * 
	 * RequestDTO → Entity → Database → ResponseDTO 
	 * ----------------------- | ------------------------------
	 * StudentRequestDTO dto  | Client se aaya data.
	 *`StudentResponseDTO`     |Client ko bhejne wala response.
	 * 
	 * 👉 Input = DTO
	 * 👉 Output = DTO
	 * Student saved = repo.save(toEntity(dto));// dto to Entity conversion bcz db understand Entity only
	 * repo.save(...)// ye db me save krta h Student Entity ko( internally INSERT query )
	 * 
	 * -----------------
	 * return toDTO(saved) : db se aaya Entity ko dto me convert
	 * 
	 * 
	 * @param dto
	 * @return
	 */
	public StudentResponseDTO save(StudentRequestDTO dto) {
		Student saved = repo.save(StudentMapper.toEntity(dto));
		return StudentMapper.toDTO(saved);
	}
	
	/**
	 * 
	 */
	public List<StudentResponseDTO> getAll(){
//		List<StudentResponseDTO> list = new ArrayList<>();
//		repo.findAll().forEach(s->list.add(StudentMapper.toDTO(s)));
//		return list;
		List<StudentResponseDTO> students = repo.findAll()
												.stream()
												.map(s->StudentMapper.toDTO(s))
												.toList();
		return students;
	}
	
	/**GET BY ID
	 * 
	 * @param id
	 * @return
	 */
	public StudentResponseDTO getById(int id) {
		Student s =  repo.findById(id).orElseThrow(()->new StudentNotFoundException("Student not found with id: " + id));
		return StudentMapper.toDTO(s);
	}
	
	/**DELETE BY ID
	 * 
	 * @param id
	 */
	public void delete(int id) {		
		Student s = repo.findById(id)
			    .orElseThrow(() -> new StudentNotFoundException(("Student not found with id: " + id)));

			repo.delete(s);
	}
	
	/**UPDATE
	 * 
	 * @param id
	 * @param dto
	 * @return
	 */
	public StudentResponseDTO update(int id,StudentRequestDTO dto) {
		Student s = repo.findById(id)
						.orElseThrow(
								()->new StudentNotFoundException("Student not found with id: " + id));
			
		s.setName(dto.getName());
		s.setAge(dto.getAge());
		
		Student updated = repo.save(s);
		return StudentMapper.toDTO(updated);
	}

		
////	public String saveStudent(Student student) {
////		// business logic
////		return "Student saved in service : " + student.getName();
////	}
//
//	/**
//	 * save the student data 
//	 * @param student
//	 * @return repository call -> repo.save(student)
//	 * */
//	public Student saveStudent(Student student) {
//		return repo.save(student);
//	}
//	
//	/**
//	 * get list of student
//	 * 
//	 * @return call repo.findAll() : select * form table-name;
//	 * */
//	public List<Student> getAllStudents(){
//		return repo.findAll();
//	}
//	
//	/***
//	 * get student by id
//	 * 
//	 * @param id
//	 */
//	public Student getStudentById(int id) {
//		return repo.findById(id).orElse(null);
//	}
//	
//	/**update existing student 
//	 * fist find by id 
//	 * then update name with new update student name
//	 * */
//	public Student updateStudent(int id, Student student) {
//		Student s = repo.findById(id).orElse(null);
//		
//		if(s != null) {
//			s.setName(student.getName());
//			s.setAge(student.getAge());
//			return repo.save(s);
//		}
//		return null;
//	}
//	
//	public String deleteStudentById(int id) {
//		repo.deleteById(id);
//		return "Student id "+id +" deleted !";
//	}
//	
//	//JPQL exact name
//	public List<Student> findByName(String name){
//		return repo.findByNameJPQL(name);
//	}
//	
//	//LIKE search
//	public List<Student> searchByName(String name){
//		return repo.searchByNameJPQL(name);
//	}
//	
//	//Native Query for student age > vale
//    public List<Student> findByAge(int age){
//        return repo.findByAgeNative(age);
//    }
// 
}
