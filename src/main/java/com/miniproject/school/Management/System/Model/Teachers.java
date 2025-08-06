package com.miniproject.school.Management.System.Model;

import com.miniproject.school.Management.System.Request.TeachersRequest;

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

public class Teachers {
	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int teacherId;
	private String teacherName;
	private String address;
	private String degree;
	private String classIncharge;
	
	@ManyToOne
	@JoinColumn(name = "class_Id")
	private Classes classes;
	
	
	public Teachers(TeachersRequest teachersRequest) {
		this.teacherName = teachersRequest.getTeacherName();
		this.degree =teachersRequest.getDegree();
		this.address = teachersRequest.getAddress();
		this.classIncharge = teachersRequest.getClassIncharge();
		this.classes = teachersRequest.getClasses();
	}


	public Teachers(Teachers teachers3) {
		
		this.teacherId = teachers3.getTeacherId();
		this.teacherName = teachers3.getTeacherName();
		this.degree =teachers3.getDegree();
		this.address = teachers3.getAddress();
		this.classIncharge = teachers3.getClassIncharge();
		this.classes = teachers3.getClasses();
		
	}

}
