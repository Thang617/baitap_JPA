package com.cybersoft.demospringjpa09.Repository;

import com.cybersoft.demospringjpa09.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}
