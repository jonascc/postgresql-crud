package com.jonas.postgresql_crud.repository;

import com.jonas.postgresql_crud.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PersonRepository extends JpaRepository<Person, Long> {
}
