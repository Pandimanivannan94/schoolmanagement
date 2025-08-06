package com.miniproject.school.Management.System.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.miniproject.school.Management.System.Model.ListType;

@Repository
public interface ListTypeRepository  extends JpaRepository<ListType, Integer>{

}
