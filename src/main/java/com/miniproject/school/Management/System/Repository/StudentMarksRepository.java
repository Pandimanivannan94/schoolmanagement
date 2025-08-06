package com.miniproject.school.Management.System.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.miniproject.school.Management.System.Model.StudentMarks;

public interface StudentMarksRepository extends JpaRepository<StudentMarks, Integer> {

}
