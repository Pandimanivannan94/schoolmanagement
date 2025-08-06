package com.miniproject.school.Management.System.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.miniproject.school.Management.System.Model.ListTypeValue;
import com.miniproject.school.Management.System.Request.ListTypeValueRequest;
import com.miniproject.school.Management.System.Response.ListTypeValueResponse;
import com.miniproject.school.Management.System.Service.ListTypeValueService;

@RestController
@RequestMapping("/v1/listtypevalue")
public class ListTypeValueController {
	@Autowired
	private  ListTypeValueService listTypeValueService;
	
	@PostMapping()
	private ResponseEntity<ListTypeValueResponse>createListTypeValues(@RequestBody ListTypeValueRequest listTypeValueRequest){
		ListTypeValue listTypeValue1 =new ListTypeValue(listTypeValueRequest);
		System.out.println("get value"+listTypeValue1);
		ListTypeValue listTypeValue2 =listTypeValueService.save(listTypeValue1);
		System.out.println("size"+listTypeValue2);
		if(listTypeValue2 !=null) {
			ListTypeValueResponse  l =new ListTypeValueResponse();
			l.setStatusCode(200);
			l.setDescription("listTypecreated sucessfully");
			return new ResponseEntity (l,HttpStatus.OK);
					
		}
		else{
			ListTypeValueResponse l =new ListTypeValueResponse();
			l.setStatusCode(500);
			l.setDescription("\"not able to create listtype");
			return new ResponseEntity (l,HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}


}
