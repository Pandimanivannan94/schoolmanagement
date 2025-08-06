package com.miniproject.school.Management.System.Response;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TeacherResponse extends ReturnResponse{
	
	private int teacherId;
	private String teacherName;
	private String address;
	private String degree;
	private String classIncharge;

}
