package com.miniproject.school.Management.System.Request;

import com.miniproject.school.Management.System.Model.ListTypeValue;
import com.miniproject.school.Management.System.Model.School;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ClassesRequest {
	private int classId;
	private String classStd;
	private String classSection;
	private School school;
	private ListTypeValue listTypeValue;

}
