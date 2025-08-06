package com.miniproject.school.Management.System.Model;

import java.util.List;

import com.miniproject.school.Management.System.Request.ListTypeRequest;
import jakarta.persistence.Column;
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
public class ListType {
	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int listTypeId;
	@Column
	private String listTypeName;
	@Column
	 private String description;
	
	 @OneToMany(mappedBy = "listType")
	 private List<ListTypeValue> listTypeValue;
	 
	 
	 public ListType(ListTypeRequest listTypeRequest) {

			this.listTypeId = listTypeRequest.getListTypeId();
			this.listTypeName = listTypeRequest.getListTypeName();
			this.description = listTypeRequest.getDescription();
			}

}
