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
import com.miniproject.school.Management.System.Model.StudentMarks;
import com.miniproject.school.Management.System.Model.Teachers;
import com.miniproject.school.Management.System.Request.StudentMarkRequest;
import com.miniproject.school.Management.System.Request.TeachersRequest;
import com.miniproject.school.Management.System.Response.StudentsMarksResponse;
import com.miniproject.school.Management.System.Response.TeacherResponse;
import com.miniproject.school.Management.System.Service.StudentMarksService;

@RestController
@RequestMapping("/mini/studentmarks")

public class StudentMarksController {
	@Autowired
	private StudentMarksService studentMarksService;

	@PostMapping
	public ResponseEntity<StudentMarks> createStudentMarks(@RequestBody StudentMarkRequest studentMarkRequest) {
		StudentMarks studentMarks1 = new StudentMarks(studentMarkRequest);
		StudentMarks studentMarks2 = studentMarksService.save(studentMarks1);
		if (studentMarks2 != null) {
			StudentsMarksResponse s = new StudentsMarksResponse();
			s.setStatusCode(200);
			s.setDescription("StudentMarks is register sucessfully....");
			return new ResponseEntity(s, HttpStatus.OK);
		} else {
			StudentsMarksResponse s = new StudentsMarksResponse();
			s.setStatusCode(500);
			s.setDescription("StudentMarks is  not able register ...");
			return new ResponseEntity(s, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PutMapping("/{markId}")
	public ResponseEntity<StudentMarks> updateStudentMarks(@PathVariable int markId,
			@RequestBody StudentMarkRequest updatedStudentMarksDetails) {
		Optional<StudentMarks> studentMark1 = studentMarksService.findById(markId);

		if (studentMark1.isPresent()) {

			StudentMarks studentMark2 = studentMark1.get();
			studentMark2.setSubject(updatedStudentMarksDetails.getSubject());
			studentMark2.setMarksObtained(updatedStudentMarksDetails.getMarksObtained());
			studentMark2.setTotalMarks(updatedStudentMarksDetails.getTotalMarks());

			if (updatedStudentMarksDetails != null) {

				StudentMarks studentMark3 = studentMarksService.save(studentMark2);	
			}
			return new ResponseEntity(studentMark3, HttpStatus.OK);
		} else {
			StudentsMarksResponse t2 = new StudentsMarksResponse();
			t2.setStatusCode(404);
			t2.setDescription("teacher with id not found");
			return new ResponseEntity(t2, HttpStatus.NOT_FOUND);
		}
	}

}
