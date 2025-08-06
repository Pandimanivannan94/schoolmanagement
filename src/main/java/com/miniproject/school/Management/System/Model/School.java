package com.miniproject.school.Management.System.Model;

import java.util.List;

import com.miniproject.school.Management.System.Request.SchoolRequest;

import jakarta.persistence.CascadeType;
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
public class School {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private int schoolId;
	private String schoolName;
	private String address;
	private String phonenumber;
	
	@OneToMany(mappedBy = "school")
	private List<Classes> classes;
	
	@ManyToOne
	@JoinColumn(name = "list_Type_Value_Id")
	private ListTypeValue listTypeValue;
	
	//constructor wise 
	public School(SchoolRequest schoolRequest) {
		
		this.schoolName =schoolRequest.getSchoolName();
		this.address = schoolRequest.getAddress();
		this.phonenumber = schoolRequest.getPhonenumber();
		this.listTypeValue=schoolRequest.getListTypeValue();
	}

	public School(School school1) {
		this.schoolId = school1.getSchoolId();
		this.schoolName = school1.getSchoolName();
		this.address = school1.getAddress();
		this.phonenumber = school1.getPhonenumber();
		this.listTypeValue=school1.getListTypeValue();
		
	}

	public School(School school, int i) {
		this.schoolId = school.getSchoolId();
	}

}
