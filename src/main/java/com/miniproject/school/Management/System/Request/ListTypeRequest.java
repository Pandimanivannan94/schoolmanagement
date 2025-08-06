package com.miniproject.school.Management.System.Request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ListTypeRequest {
	private int listTypeId;
	 private String listTypeName;
	 private String description;
	 

}
