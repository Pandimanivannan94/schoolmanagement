package com.miniproject.school.Management.System.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponse  extends ReturnResponse{
	
	private int studentId;
	private String studentName;
	private String regNumber;
	private String address;
	private String phNumber;

}
