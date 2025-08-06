package com.miniproject.school.Management.System.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.miniproject.school.Management.System.Model.ListType;
import com.miniproject.school.Management.System.Request.ListTypeRequest;
import com.miniproject.school.Management.System.Response.ListTypeResponse;
import com.miniproject.school.Management.System.Service.ListTypeService;

@RestController
@RequestMapping ("/v1/listtype")
public class ListTypeController {
	@Autowired
	private ListTypeService listTypeService;
	@PostMapping
	private ResponseEntity<ListType>createListType(@RequestBody ListTypeRequest listTypeRequest){
		
		ListType listType1 =new ListType(listTypeRequest);
		System.out.println("size"+listType1);
		ListType listType2 =listTypeService.save(listType1);
		if(listType2 !=null) {
			ListTypeResponse  l =new ListTypeResponse();
			l.setStatusCode(200);
			l.setDescription("listTypecreated sucessfully");
			return new ResponseEntity(l,HttpStatus.OK);
					
		}
		else{
			ListTypeResponse l =new ListTypeResponse();
			l.setStatusCode(500);
			l.setDescription("\"not able to create listtype");
			return new ResponseEntity(l,HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	

}
