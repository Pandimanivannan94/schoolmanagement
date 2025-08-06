package com.miniproject.school.Management.System.Model;

import com.miniproject.school.Management.System.Request.StudentsRequest;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Students {
	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int studentId;
	private String studentName;
	private String regNumber;
	private String address;
	private String phNumber;
	
	@ManyToOne
	@JoinColumn(name = "class_Id")
	private Classes classes;
	
	@ManyToOne
	@JoinColumn(name = "marks_Id")
	private StudentMarks studentMarks;
	
	@ManyToOne
	@JoinColumn(name = "list_Type_Value_Id")
	private ListTypeValue listTypeValue;
	
	public Students(StudentsRequest studentsRequest) {
		this.studentName =studentsRequest.getStudentName();
		this.regNumber = studentsRequest.getRegNumber();
		this.address = studentsRequest.getAddress();
		this.phNumber = studentsRequest.getPhNumber();
		this.classes = studentsRequest.getClasses();
		this.studentMarks = studentsRequest.getStudentMarks();
		this.listTypeValue = studentsRequest.getListTypeValue();

	}

	public Students(Students students3) {
		this.studentId = students3.getStudentId();
		this.studentName =students3.getStudentName();
		this.regNumber = students3.getRegNumber();
		this.address = students3.getAddress();
		this.phNumber = students3.getPhNumber();
		this.classes = students3.getClasses();
		this.studentMarks = students3.getStudentMarks();
		this.listTypeValue = students3.getListTypeValue();
	}


}
