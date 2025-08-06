package com.miniproject.school.Management.System.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentsMarksResponse extends ReturnResponse{
	private int marksId;
	private String subject;
	private Integer marksObtained;
	private Integer totalMarks;

}
