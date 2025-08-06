package com.miniproject.school.Management.System.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.miniproject.school.Management.System.Model.Students;

public interface StudentsRepository extends JpaRepository<Students, Integer> {

}
