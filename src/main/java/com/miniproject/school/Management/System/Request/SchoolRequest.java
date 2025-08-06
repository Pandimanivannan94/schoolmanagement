package com.miniproject.school.Management.System.Request;

import com.miniproject.school.Management.System.Model.ListTypeValue;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class SchoolRequest {
	private String schoolName;
	private String address;
	private String phonenumber;
	private ListTypeValue listTypeValue;

}
