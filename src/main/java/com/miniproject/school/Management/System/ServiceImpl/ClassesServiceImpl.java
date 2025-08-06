package com.miniproject.school.Management.System.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.miniproject.school.Management.System.Model.Classes;
import com.miniproject.school.Management.System.Repository.ClassesRepository;
import com.miniproject.school.Management.System.Service.ClassesService;

@Service
public class ClassesServiceImpl  implements ClassesService{
	
	@Autowired
	private ClassesRepository classesRepository;

	@Override
	public Classes save(Classes classes1) {
		return classesRepository.save(classes1);
	}

	@Override
	public Optional<Classes> findById(int classId) {
		return classesRepository.findById(classId);
	}

	@Override
	public List<Classes> findAll() {
		return classesRepository.findAll();
	}

	
	

}
