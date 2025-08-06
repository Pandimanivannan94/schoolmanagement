package com.miniproject.school.Management.System.Request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentMarkRequest {
	private int marksId;
	private String subject;
	private Integer marksObtained;
	private Integer totalMarks;

}
