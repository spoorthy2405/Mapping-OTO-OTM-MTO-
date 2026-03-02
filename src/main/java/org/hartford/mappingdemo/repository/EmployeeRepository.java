package org.hartford.mappingdemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.hartford.mappingdemo.model.employee;

public interface EmployeeRepository extends JpaRepository<employee, Long> {
}