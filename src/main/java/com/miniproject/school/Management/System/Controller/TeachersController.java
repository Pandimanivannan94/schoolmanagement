package com.miniproject.school.Management.System.Controller;import java.util.ArrayList;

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
import com.miniproject.school.Management.System.Model.Teachers;
import com.miniproject.school.Management.System.Request.TeachersRequest;
import com.miniproject.school.Management.System.Response.StudentResponse;
import com.miniproject.school.Management.System.Response.TeacherResponse;
import com.miniproject.school.Management.System.Service.TeachersService;

@RestController
@RequestMapping("/mini/teachers")

public class TeachersController {
	@Autowired
	private TeachersService teachersService;

	@PostMapping
	public ResponseEntity<Teachers> createTeachers(@RequestBody TeachersRequest teachersRequest) {
		Teachers teachers1 = new Teachers(teachersRequest);
		Teachers teachers2 = teachersService.save(teachers1);
		if (teachers2 != null) {
			TeacherResponse ts = new TeacherResponse();
			ts.setStatusCode(200);
			ts.setDescription("teacher data report create a sucessfully...");
			return new ResponseEntity(ts, HttpStatus.OK);

		} else {
			TeacherResponse ts = new TeacherResponse();
			ts.setStatusCode(500);
			ts.setDescription("teacher data report not able...");
			return new ResponseEntity(ts, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@PutMapping("/{teacherId}")
	public ResponseEntity<Teachers> updateTeachers(@PathVariable int teacherId,
			@RequestBody TeachersRequest updatedTeacherDetails) {
		Optional<Teachers> teacher1 = teachersService.findById(teacherId);

		if (teacher1.isPresent()) {
//	    	Teachers teachers1 = new Teachers();
			Teachers teacher2 = teacher1.get();
			teacher2.setTeacherName(updatedTeacherDetails.getTeacherName());
			teacher2.setAddress(updatedTeacherDetails.getAddress());
			teacher2.setClassIncharge(updatedTeacherDetails.getClassIncharge());
			teacher2.setDegree(updatedTeacherDetails.getDegree());

			if (updatedTeacherDetails.getClasses() != null) {
				teacher2.setClasses(updatedTeacherDetails.getClasses());
				Teachers teacher3 = teachersService.save(teacher2);
			}
			TeacherResponse t1 = new TeacherResponse();
			t1.setStatusCode(200);
			t1.setDescription("teacherId updated sucessfully....");
			return new ResponseEntity(t1, HttpStatus.OK);
		} else {
			TeacherResponse t2 = new TeacherResponse();
			t2.setStatusCode(404);
			t2.setDescription("teacher with id not found");
			return new ResponseEntity(t2, HttpStatus.NOT_FOUND);
		}
	}

	@GetMapping
	public ResponseEntity<Teachers> getAllTeachers() {
		List<Teachers> teachers1 = new ArrayList<Teachers>();
		List<Teachers> teachers2 = teachersService.findAll();

		if (!teachers2.isEmpty()) {
			for (Teachers teachers3 : teachers2) {
				Teachers teachers4 = new Teachers(teachers3);
				if (teachers4.getClasses() != null) {
					Classes classes1 = new Classes(teachers4.getClasses(), 0, 0);
					teachers4.setClasses(classes1);
					teachers1.add(teachers4);
				}

			}
			return new ResponseEntity(teachers1, HttpStatus.OK);

		} else {
			TeacherResponse respo = new TeacherResponse();
			respo.setStatusCode(400);
			respo.setDescription("teacherID is not take values....");
			return new ResponseEntity(respo, HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping("/{teacherId}")
	public ResponseEntity<Teachers> getTeachers(@PathVariable int teacherId) {
		Optional<Teachers> teacher1 = teachersService.findById(teacherId);
		
		if (teacher1.isPresent()) {
			Teachers teacher2 = teacher1.get();
			Teachers teacher3 = new Teachers(teacher2);
			if (teacher3.getClasses() != null) {
				Classes classes1 = new Classes(teacher3.getClasses(),0,0);
				teacher3.setClasses(classes1);
				return new ResponseEntity(teacher3 ,HttpStatus.OK);
			} else {
				TeacherResponse response = new TeacherResponse();
				response.setStatusCode(400);
				response.setDescription("teacher with this status is deleted");
				return new ResponseEntity(response, HttpStatus.BAD_REQUEST);
			}
		} else {
			TeacherResponse response = new TeacherResponse();
			response.setStatusCode(404);
			response.setDescription("teacher with id not found");
			return new ResponseEntity(response, HttpStatus.NOT_FOUND);
		}
	}

}
