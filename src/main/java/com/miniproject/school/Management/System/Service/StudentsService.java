package com.miniproject.school.Management.System.Service;

import java.util.List;
import java.util.Optional;

import com.miniproject.school.Management.System.Model.Students;

public interface StudentsService {

	Students save(Students students1);

	Optional<Students> findById(int studentId);

	List<Students> findAll();

}
