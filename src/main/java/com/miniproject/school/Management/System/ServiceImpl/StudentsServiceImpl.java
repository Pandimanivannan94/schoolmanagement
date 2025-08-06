package com.miniproject.school.Management.System.ServiceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.miniproject.school.Management.System.Model.Students;
import com.miniproject.school.Management.System.Repository.StudentsRepository;
import com.miniproject.school.Management.System.Service.StudentsService;

@Service
public class StudentsServiceImpl implements StudentsService{
	@Autowired
	private StudentsRepository studentsRepository;

	@Override
	public Students save(Students students1) {
		return studentsRepository.save(students1);
	}

	@Override
	public Optional<Students> findById(int studentId) {
		return studentsRepository.findById(studentId);
	}

	@Override
	public List<Students> findAll() {
		return studentsRepository.findAll();
	}

}
