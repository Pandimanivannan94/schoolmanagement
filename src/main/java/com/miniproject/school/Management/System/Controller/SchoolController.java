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
import com.miniproject.school.Management.System.Model.ListTypeValue;
import com.miniproject.school.Management.System.Model.School;
import com.miniproject.school.Management.System.Request.SchoolRequest;
import com.miniproject.school.Management.System.Response.SchoolResponse;
import com.miniproject.school.Management.System.Service.SchoolService;

@RestController
@RequestMapping("/mini/schools")

public class SchoolController {
	@Autowired
	private SchoolService schoolService;
	
	@PostMapping
	public ResponseEntity<School> createSchool(@RequestBody SchoolRequest schoolRequest){
		School school1 = new School(schoolRequest);
		School school2 = schoolService.saveSchool(school1);
		if(school2!=null) {
			SchoolResponse s = new SchoolResponse();
			s.setStatusCode(200);
			s.setDescription("school created sucessfully");
			return new ResponseEntity(s,HttpStatus.OK);
		}
		else {
			SchoolResponse s = new SchoolResponse();
			s.setStatusCode(404);
			s.setDescription("school to unable created");
			return new ResponseEntity(s,HttpStatus.NOT_FOUND);
			
		}
	}
	
	@PutMapping("/{schoolId}")
	public ResponseEntity<School> updateSchool(@PathVariable int schoolId, @RequestBody SchoolRequest updatedSchoolDetails) {
	    Optional<School> schoolOptional = schoolService.findById(schoolId);

	    if (schoolOptional.isPresent()) {
	        School existingSchool = schoolOptional.get();
	        existingSchool.setSchoolName(updatedSchoolDetails.getSchoolName());
	        existingSchool.setAddress(updatedSchoolDetails.getAddress());
	        existingSchool.setPhonenumber(updatedSchoolDetails.getPhonenumber());

	        if (updatedSchoolDetails.getListTypeValue() != null) {
	            existingSchool.setListTypeValue(updatedSchoolDetails.getListTypeValue());
	            School updatedSchool = schoolService.save(existingSchool);
	        }	        
	        SchoolResponse s2 = new SchoolResponse();
	    	s2.setStatusCode(200);
			s2.setDescription("schoolId updated sucessfully....");
			return new ResponseEntity(s2, HttpStatus.OK);
	    } else {
	    	SchoolResponse s2 = new SchoolResponse();
	    	s2.setStatusCode(404);
			s2.setDescription("school with id not found");
			return new ResponseEntity(s2, HttpStatus.NOT_FOUND);
	    }
	}
	
	@GetMapping
	public ResponseEntity<School> getAllSchools() {
	    List<School> schools1 = new ArrayList<School>();
	    List<School> schools = schoolService.findAll();

	    if (!schools.isEmpty()) {
	        for (School school1 : schools) {
	            School newSchool = new School(school1);
	            if (newSchool.getListTypeValue() != null && newSchool.getListTypeValue().getListTypeValueId() != 4) {
	                ListTypeValue listTypeValue = new ListTypeValue(newSchool.getListTypeValue(), 0);
	                newSchool.setListTypeValue(listTypeValue);
	                schools1.add(newSchool);
	            }
	        }
	        return new ResponseEntity(schools1, HttpStatus.OK);
	    }else {
	    	SchoolResponse respo = new SchoolResponse();
	    	respo.setStatusCode(400);
	    	respo.setDescription("schoolId is not take values....");
	    	return new ResponseEntity(respo, HttpStatus.OK);
	    }	    
	}
	
	@GetMapping("/{schoolId}")
	public ResponseEntity<School> getSchool(@PathVariable int schoolId) {
	    Optional<School> schoolOptial = schoolService.findById(schoolId);

	    if (schoolOptial.isPresent()) {
	        School school1 = schoolOptial.get();
	        School newSchool = new School(school1); 

	        if (newSchool.getListTypeValue() != null && newSchool.getListTypeValue().getListTypeValueId() != 4) {
	            ListTypeValue listTypeValue = new ListTypeValue(newSchool.getListTypeValue(), 0);
	            newSchool.setListTypeValue(listTypeValue);

	            return new ResponseEntity<>(newSchool, HttpStatus.OK);
	        } else {
	            SchoolResponse response = new SchoolResponse();
	            response.setStatusCode(400);
	            response.setDescription("School with this status is deleted");
	            return new ResponseEntity(response, HttpStatus.BAD_REQUEST);
	        }
	    } else {
	        SchoolResponse response = new SchoolResponse();
	        response.setStatusCode(404);
	        response.setDescription("School with id not found");
	        return new ResponseEntity(response, HttpStatus.NOT_FOUND);
	    }
	}
}
