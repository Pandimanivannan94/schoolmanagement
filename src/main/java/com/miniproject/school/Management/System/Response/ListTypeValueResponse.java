package com.miniproject.school.Management.System.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ListTypeValueResponse {
	private int listTypeValueId;
	
	private String listTypeValueName;
	
	private String description;
	
	private Integer StatusCode;

}
