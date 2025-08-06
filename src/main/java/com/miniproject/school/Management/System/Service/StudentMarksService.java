package com.miniproject.school.Management.System.Service;

import java.util.List;
import java.util.Optional;

import com.miniproject.school.Management.System.Model.StudentMarks;
import com.miniproject.school.Management.System.Request.StudentMarkRequest;

public interface StudentMarksService {

	StudentMarks save(StudentMarks studentMarks1);

	Optional<StudentMarks> findById(int markId);

	

	

	

}
