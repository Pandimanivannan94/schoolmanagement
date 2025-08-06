package com.miniproject.school.Management.System.Model;

import java.util.List;

import com.miniproject.school.Management.System.Request.ListTypeValueRequest;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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

public class ListTypeValue {
	


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int listTypeValueId;
	@Column
	private String listTypeValueName;
	@Column
	private String description;
	
	@ManyToOne
	@JoinColumn(name = "LIST_TYPE_ID")
	private ListType listType;
	
	@OneToMany(mappedBy = "listTypeValue")
	private List<School> school;
	
	@OneToMany(mappedBy = "listTypeValue")
	private List<Students> students;
	
	@OneToMany(mappedBy = "listTypeValue")
	private List<Classes> classes;
	

	public ListTypeValue(ListTypeValueRequest listTypeValueRequest) {
		this.listTypeValueId = listTypeValueRequest.getListTypeValueId();
		this .listTypeValueName = listTypeValueRequest.getListTypeValueName();
		this.description = listTypeValueRequest.getDescription();
		this.listType = listTypeValueRequest.getListType();
	}


	public ListTypeValue(ListTypeValue listTypeValue, int i) {
		this.listTypeValueId = listTypeValue.getListTypeValueId();
	}


	public ListTypeValue(ListTypeValue listTypeValue, int i, boolean b) {
		this.listTypeValueId = listTypeValue.getListTypeValueId();
		
	}
	 

}
