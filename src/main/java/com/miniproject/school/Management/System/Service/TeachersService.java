package com.miniproject.school.Management.System.Service;

import java.util.List;
import java.util.Optional;

import com.miniproject.school.Management.System.Model.Teachers;

public interface TeachersService {

	Teachers save(Teachers teachers1);

	Optional<Teachers> findById(int teacherId);

	List<Teachers> findAll();

}
