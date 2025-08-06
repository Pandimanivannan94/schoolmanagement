package com.miniproject.school.Management.System.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ListTypeResponse {
	private int listTypeId;
	 private String listTypeName;
	 private Integer statusCode;
	 private String description;
	

}
