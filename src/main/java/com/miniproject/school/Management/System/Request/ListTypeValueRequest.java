package com.miniproject.school.Management.System.Request;

import com.miniproject.school.Management.System.Model.ListType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ListTypeValueRequest {
	
	private int listTypeValueId;
	
	private String listTypeValueName;
	
	private String description;
	
	private ListType listType;

}
