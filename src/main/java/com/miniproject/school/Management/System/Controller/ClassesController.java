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
import com.miniproject.school.Management.System.Model.School;
import com.miniproject.school.Management.System.Request.ClassesRequest;
import com.miniproject.school.Management.System.Response.ClassesResponse;
import com.miniproject.school.Management.System.Service.ClassesService;

@RestController
@RequestMapping("/mini/classes")
public class ClassesController {
	@Autowired
	private ClassesService classesService;
	@PostMapping("")
	public ResponseEntity<Classes> createClasses(@RequestBody ClassesRequest classesRequest){
		Classes classes1 = new Classes(classesRequest);
		Classes classes2 = classesService.save(classes1);
		if(classes2!=null) {
			ClassesResponse cs = new ClassesResponse();
			cs.setStatusCode(200);
			cs.setDescription("class room created sucessfully");
			return  new ResponseEntity(cs,HttpStatus.OK);
		
		}else {
			ClassesResponse cs = new ClassesResponse();
			cs.setStatusCode(500);
			cs.setDescription("class room not to create ");
			return  new ResponseEntity(cs,HttpStatus.INTERNAL_SERVER_ERROR);
			
		}
		
	}
	
	@PutMapping("/{classId}")
	public ResponseEntity<Classes> updateSchool(@PathVariable int classId, @RequestBody ClassesRequest updatedClassesDetails) {
	    Optional<Classes> classesOptional = classesService.findById(classId);

	    if (classesOptional.isPresent()) {
	        Classes classes1 = classesOptional.get();
	        classes1.setClassStd(updatedClassesDetails.getClassStd());
	        classes1.setClassSection(updatedClassesDetails.getClassSection());
	        classes1.setSchool(updatedClassesDetails.getSchool());
	        classes1.setListTypeValue(updatedClassesDetails.getListTypeValue());

	        if (updatedClassesDetails.getListTypeValue() != null) {
	        	classes1.setListTypeValue(updatedClassesDetails.getListTypeValue());
	        	Classes updatedclasses = classesService.save(classes1);
	        }	        
	        ClassesResponse cs = new ClassesResponse();
	    	cs.setStatusCode(200);
			cs.setDescription("classId updated sucessfully....");
			return new ResponseEntity(cs, HttpStatus.OK);
	    } else {
	    	ClassesResponse cs = new ClassesResponse();
	    	cs.setStatusCode(404);
			cs.setDescription("classes with id not found");
			return new ResponseEntity(cs, HttpStatus.NOT_FOUND);
	    }
	}
	
	@GetMapping
	public ResponseEntity<Classes> getAllClasses() {
	    List<Classes> classes1 = new ArrayList<Classes>();
	    List<Classes> classes = classesService.findAll();
	   

	    if (!classes.isEmpty()) {
	        for (Classes classes2: classes) {
	        	Classes classes3 = new Classes(classes2);
	        	if(classes3.getSchool()!=null) {
	        		School schooles1 =new School(classes3.getSchool(),0);
	        		classes3.setSchool(schooles1);
	        		classes1.add(classes3);
	        	}
	            if (classes3.getListTypeValue() != null && classes3.getListTypeValue().getListTypeValueId() != 4) {
	                ListTypeValue listTypeValue = new ListTypeValue(classes3.getListTypeValue(), 0);
	               
	                classes3.setListTypeValue(listTypeValue);
	                
	                classes1.add(classes3);
	              
	            }
	        }
	        
	        
	        return new ResponseEntity(classes1, HttpStatus.OK);
	        
	    }else {
	    	ClassesResponse respo = new ClassesResponse();
	    	respo.setStatusCode(400);
	    	respo.setDescription("classId is not take values....");
	    	return new ResponseEntity(respo, HttpStatus.BAD_REQUEST);
	    }	    
	}
	
	@GetMapping("/{classId}")
	public ResponseEntity<Classes> getClasses(@PathVariable int classId) {
	    Optional<Classes> classes1 = classesService.findById(classId);

	    if (classes1.isPresent()) {
	    	Classes classes4 = classes1.get();
	    	Classes classes3 = new Classes(classes4,0); 
	    	if(classes3.getSchool()!= null) {
	    		School schooles1 =new School(classes3.getSchool(),0);
        		classes3.setSchool(schooles1);
	    	}

	        if (classes3.getListTypeValue() != null && classes3.getListTypeValue().getListTypeValueId() != 4) {
	            ListTypeValue listTypeValue = new ListTypeValue(classes3.getListTypeValue(), 0);
	            classes3.setListTypeValue(listTypeValue);

	            return new ResponseEntity(classes3, HttpStatus.OK);
	        } else {
	        	ClassesResponse response = new ClassesResponse();
	            response.setStatusCode(400);
	            response.setDescription("Classes with this status is deleted");
	            return new ResponseEntity(response, HttpStatus.BAD_REQUEST);
	        }
	    } else {
	        ClassesResponse response = new ClassesResponse();
	        response.setStatusCode(404);
	        response.setDescription("Classes with id not found");
	        return new ResponseEntity(response, HttpStatus.NOT_FOUND);
	    }
	}
}
