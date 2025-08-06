package com.miniproject.school.Management.System.Request;

import com.miniproject.school.Management.System.Model.Classes;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TeachersRequest {
	private int teacherId;
	private String teacherName;
	private String address;
	private String degree;
	private String classIncharge;
	private Classes classes;
	

}
