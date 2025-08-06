package com.miniproject.school.Management.System.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.miniproject.school.Management.System.Model.ListTypeValue;
import com.miniproject.school.Management.System.Model.School;
import com.miniproject.school.Management.System.Repository.ListTypeValueRepository;
import com.miniproject.school.Management.System.Repository.SchoolRepository;
import com.miniproject.school.Management.System.Service.SchoolService;

@Service
public class schoolServiceImpl implements SchoolService {
	
	@Autowired
	private SchoolRepository schoolRepository;
	
	@Autowired
	private ListTypeValueRepository listTypeValueRepository;

	@Override
	public School saveSchool(School school1) {
		return schoolRepository.save(school1);

	}

	@Override
	public Optional<School> findById(int schoolId) {
	return schoolRepository.findById(schoolId);
	}

	@Override
	public School save(School existingSchool) {
		return schoolRepository.save(existingSchool);
	}

	@Override
	public List<School> findAll() {
		return schoolRepository.findAll();
	}
}
