package com.miniproject.school.Management.System.Model;

import java.util.List;

import com.miniproject.school.Management.System.Request.ClassesRequest;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Classes {
	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private int classId;
	private String classStd;
	private String classSection;
	
	
	@ManyToOne
	@JoinColumn(name = "school_Id")
	private School school;
	
	 @OneToMany(mappedBy = "classes")
	 private List<Students> students;
	 
	 @OneToMany(mappedBy = "classes")
	 private List<Teachers> teachers;
	 
	 @ManyToOne
		@JoinColumn(name = "list_Type_Value_Id")
		private ListTypeValue listTypeValue;
	 
	 
	 public Classes(ClassesRequest classesRequest) {
		 
		 this.classStd = classesRequest.getClassStd();
		 this.classSection = classesRequest.getClassSection();
		 this.school = classesRequest.getSchool();
		 this.listTypeValue =classesRequest.getListTypeValue();
			
		}


	public Classes(Classes classes2) {
		this.classId = classes2.getClassId();
		this.classStd = classes2.getClassStd();
		this.classSection = classes2.getClassSection();
		this.school = classes2.getSchool();
		this.listTypeValue =classes2.getListTypeValue();
			
	}


	public Classes(Classes classes4, int i) {
		this.classId = classes4.getClassId();
		this.classStd = classes4.getClassStd();
		this.classSection = classes4.getClassSection();
		this.school = classes4.getSchool();
		this.listTypeValue =classes4.getListTypeValue();
		
	}


	public Classes(Classes classes, int i, boolean b) {
		this.classId = classes.getClassId();
	}


	public Classes(Classes classes, int i, int j) {
		this.classId = classes.getClassId();

	}


}


	 

