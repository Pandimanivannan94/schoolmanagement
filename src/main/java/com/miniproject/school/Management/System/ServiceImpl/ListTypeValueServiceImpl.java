package com.miniproject.school.Management.System.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.miniproject.school.Management.System.Model.ListTypeValue;
import com.miniproject.school.Management.System.Repository.ListTypeValueRepository;
import com.miniproject.school.Management.System.Service.ListTypeValueService;

@Service
public class ListTypeValueServiceImpl  implements ListTypeValueService{
	@Autowired
	private  ListTypeValueRepository listTypeValueRepository;

	@Override
	public ListTypeValue save(ListTypeValue listTypeValue1) {
		
		return listTypeValueRepository.save(listTypeValue1);
	}
	

}
