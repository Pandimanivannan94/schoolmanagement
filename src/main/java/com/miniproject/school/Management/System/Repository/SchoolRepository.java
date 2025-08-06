package com.miniproject.school.Management.System.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.miniproject.school.Management.System.Model.School;

public interface SchoolRepository extends JpaRepository<School, Integer> {

}
