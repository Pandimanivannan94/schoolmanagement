package com.miniproject.school.Management.System.Service;

import java.util.List;
import java.util.Optional;

import com.miniproject.school.Management.System.Model.Classes;

public interface ClassesService {

	Classes save(Classes classes1);

	Optional<Classes> findById(int classId);

	List<Classes> findAll();

	

}
