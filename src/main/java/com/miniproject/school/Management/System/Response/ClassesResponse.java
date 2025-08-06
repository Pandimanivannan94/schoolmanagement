package com.miniproject.school.Management.System.Response;

import com.miniproject.school.Management.System.Model.ListTypeValue;
import com.miniproject.school.Management.System.Model.School;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor

public class ClassesResponse  extends ReturnResponse{
	private String classStd;
	private String classSection;
	private School school;
	private ListTypeValue listTypeValue;

}
