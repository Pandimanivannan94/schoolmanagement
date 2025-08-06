package com.miniproject.school.Management.System.Model;

import java.util.List;

import com.miniproject.school.Management.System.Request.StudentMarkRequest;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentMarks {
	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private int marksId;
	private String subject;
	private Integer marksObtained;
	private Integer totalMarks;
	
	@OneToMany(mappedBy = "studentMarks")
	 private List<Students> students;
	
	public StudentMarks(StudentMarkRequest studentMarkRequest) {
		this.marksId = studentMarkRequest.getMarksId();
		this.subject = studentMarkRequest.getSubject();
		this.marksObtained = studentMarkRequest.getMarksObtained();
		this.totalMarks = studentMarkRequest.getTotalMarks();
	}

	public StudentMarks(StudentMarks studentMarks, int i) {
		this.marksId = studentMarks.getMarksId();
	}
	
	

}
