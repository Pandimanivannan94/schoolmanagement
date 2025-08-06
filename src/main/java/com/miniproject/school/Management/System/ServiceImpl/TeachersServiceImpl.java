package com.miniproject.school.Management.System.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.miniproject.school.Management.System.Model.Teachers;
import com.miniproject.school.Management.System.Repository.TeachersRepository;
import com.miniproject.school.Management.System.Service.TeachersService;

@Service
public class TeachersServiceImpl implements TeachersService {
	@Autowired
	private TeachersRepository teachersRepository;

	@Override
	public Teachers save(Teachers teachers1) {
		return teachersRepository.save(teachers1);
	}

	@Override
	public Optional<Teachers> findById(int teacherId) {
		return teachersRepository.findById(teacherId);
	}

	@Override
	public List<Teachers> findAll() {
		return teachersRepository.findAll();
	}

}
