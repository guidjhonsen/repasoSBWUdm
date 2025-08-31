package com.guidjhonsen.curso.springboot.jpa.springboot_jpa.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.guidjhonsen.curso.springboot.jpa.springboot_jpa.entities.Person;

public interface PersonRepository extends CrudRepository<Person, Long> {
    List<Person> findByProgrammingLanguage(String programmingLanguage);


    @Query("SELECT p FROM Person p WHERE p.programmingLanguage = ?1 and p.name = ?2")
    List<Person> buscarByProgrammingLanguage(String programmingLanguage, String name);

    @Query("SELECT p.name, p.programmingLanguage FROM Person p")//WHERE p.programmingLanguage = ?1 and p.name = ?2")
    List<Object[]> obtenerPersonData();//String programmingLanguage, String name);
}
