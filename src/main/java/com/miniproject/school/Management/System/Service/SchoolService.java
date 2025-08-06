package com.miniproject.school.Management.System.Service;

import java.util.List;
import java.util.Optional;

import com.miniproject.school.Management.System.Model.School;

public interface SchoolService {

	School saveSchool(School school1);

	Optional<School> findById(int schoolId);

	School save(School existingSchool);

	List<School> findAll();

}
