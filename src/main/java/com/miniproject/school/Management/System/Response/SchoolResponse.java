package com.miniproject.school.Management.System.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class SchoolResponse extends ReturnResponse {
	
	private String schoolName;
	private String address;
	private String phonenumber;	

}
