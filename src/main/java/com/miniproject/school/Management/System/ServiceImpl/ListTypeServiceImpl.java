package com.miniproject.school.Management.System.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.miniproject.school.Management.System.Model.ListType;
import com.miniproject.school.Management.System.Repository.ListTypeRepository;
import com.miniproject.school.Management.System.Service.ListTypeService;

@Service

public class ListTypeServiceImpl  implements ListTypeService{
	
	@Autowired
	private ListTypeRepository listTypeRepository;

	@Override
	public ListType save(ListType listType1) {
		return listTypeRepository.save(listType1);
	}
	
	

}
