package com.miniproject.school.Management.System.Request;

import com.miniproject.school.Management.System.Model.Classes;
import com.miniproject.school.Management.System.Model.ListTypeValue;
import com.miniproject.school.Management.System.Model.StudentMarks;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class StudentsRequest {
	private int studentId;
	private String studentName;
	private String regNumber;
	private String address;
	private String phNumber;
	private Classes classes;
	private StudentMarks studentMarks;
	private ListTypeValue listTypeValue;

}
