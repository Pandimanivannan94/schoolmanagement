package com.miniproject.school.Management.System.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.miniproject.school.Management.System.Model.Classes;
import com.miniproject.school.Management.System.Model.ListTypeValue;
import com.miniproject.school.Management.System.Model.StudentMarks;
import com.miniproject.school.Management.System.Model.Students;
import com.miniproject.school.Management.System.Request.StudentsRequest;
import com.miniproject.school.Management.System.Response.StudentResponse;
import com.miniproject.school.Management.System.Service.StudentsService;

@RestController
@RequestMapping("/mini/students")
public class StudentsController {
	@Autowired
	private StudentsService studentsService;

	@PostMapping
	public ResponseEntity<Students> createStudents(@RequestBody StudentsRequest studentsRequest) {

		Students students1 = new Students(studentsRequest);
		Students students2 = studentsService.save(students1);

		if (students2 != null) {
			StudentResponse sr = new StudentResponse();
			sr.setStatusCode(200);
			sr.setDescription("student created sucessfully...");
			return new ResponseEntity(sr, HttpStatus.OK);
		} else {
			StudentResponse sr = new StudentResponse();
			sr.setStatusCode(500);
			sr.setDescription("student not create...");
			return new ResponseEntity(sr, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PutMapping("/{studentId}")
	public ResponseEntity<Students> updateSchool(@PathVariable int studentId,
			@RequestBody StudentsRequest updateStudentsRequest) {
		Optional<Students> students1 = studentsService.findById(studentId);

		if (students1.isPresent()) {
			Students existingStudents = students1.get();
			existingStudents.setStudentName(updateStudentsRequest.getStudentName());
			existingStudents.setAddress(updateStudentsRequest.getAddress());
			existingStudents.setPhNumber(updateStudentsRequest.getPhNumber());
			existingStudents.setListTypeValue(updateStudentsRequest.getListTypeValue());

			if (updateStudentsRequest.getListTypeValue() != null) {
				existingStudents.setListTypeValue(updateStudentsRequest.getListTypeValue());
				Students updatedStudent = studentsService.save(existingStudents);
			}
			StudentResponse s2 = new StudentResponse();
			s2.setStatusCode(200);
			s2.setDescription("studentsId updated sucessfully....");
			return new ResponseEntity(s2, HttpStatus.OK);
		} else {
			StudentResponse s2 = new StudentResponse();
			s2.setStatusCode(404);
			s2.setDescription("students with id not found");
			return new ResponseEntity(s2, HttpStatus.NOT_FOUND);
		}
	}

	@GetMapping
	public ResponseEntity<Students> getAllStudents() {
		List<Students> students1 = new ArrayList<Students>();
		List<Students> students2 = studentsService.findAll();

		if (!students2.isEmpty()) {
			for (Students students3 : students2) {
				Students studentupdate = new Students(students3);
				if (studentupdate.getClasses() != null) {
					Classes classes1 = new Classes(studentupdate.getClasses(), 0, true);
					studentupdate.setClasses(classes1);
					students1.add(studentupdate);
				}
				if (studentupdate.getStudentMarks() != null) {
					StudentMarks newStudent1 = new StudentMarks(studentupdate.getStudentMarks(), 0);
					studentupdate.setStudentMarks(newStudent1);
					students1.add(studentupdate);
				}
				if (studentupdate.getListTypeValue() != null
						&& studentupdate.getListTypeValue().getListTypeValueId() != 4) {
					ListTypeValue listTypeValue = new ListTypeValue(studentupdate.getListTypeValue(), 0);
					studentupdate.setListTypeValue(listTypeValue);
					students1.add(studentupdate);
				}
			}
			return new ResponseEntity(students1, HttpStatus.OK);
		} else {
			StudentResponse respo = new StudentResponse();
			respo.setStatusCode(400);
			respo.setDescription("studentId is not take values....");
			return new ResponseEntity(respo, HttpStatus.OK);
		}
	}

	@GetMapping("/{studentId}")
	public ResponseEntity<Students> getStudents(@PathVariable int studentId) {
		Optional<Students> student1 = studentsService.findById(studentId);

		if (student1.isPresent()) {
			Students student2 = student1.get();
			Students student3 = new Students(student2);
			if (student3.getClasses() != null) {
				Classes classes1 = new Classes(student3.getClasses(), 0, true);
				student3.setClasses(classes1);
			}
			if (student3.getStudentMarks() != null) {
				StudentMarks newStudent1 = new StudentMarks(student3.getStudentMarks(), 0);
				student3.setStudentMarks(newStudent1);

			}
			if (student3.getListTypeValue() != null && student3.getListTypeValue().getListTypeValueId() != 4) {
				ListTypeValue listTypeValue = new ListTypeValue(student3.getListTypeValue(), 0);
				student3.setListTypeValue(listTypeValue);
				return new ResponseEntity(student3, HttpStatus.OK);
			} else {
				StudentResponse response = new StudentResponse();
				response.setStatusCode(400);
				response.setDescription("Student with this status is deleted");
				return new ResponseEntity(response, HttpStatus.BAD_REQUEST);
			}
		} else {
			StudentResponse response = new StudentResponse();
			response.setStatusCode(404);
			response.setDescription("Student with id not found");
			return new ResponseEntity(response, HttpStatus.NOT_FOUND);
		}
	}

}
