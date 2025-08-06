package com.miniproject.school.Management.System.ServiceImpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.miniproject.school.Management.System.Model.StudentMarks;
import com.miniproject.school.Management.System.Repository.StudentMarksRepository;
import com.miniproject.school.Management.System.Request.StudentMarkRequest;
import com.miniproject.school.Management.System.Service.StudentMarksService;

@Service
public class StudentMarkServiceImpl  implements StudentMarksService{
	
	@Autowired
	private StudentMarksRepository studentMarksRepository;

	@Override
	public StudentMarks save(StudentMarks studentMarks1) {
		return studentMarksRepository.save(studentMarks1);
	}

	@Override
	public Optional<StudentMarks> findById(int markId) {
		return studentMarksRepository.findById(markId);
	}

	

}
