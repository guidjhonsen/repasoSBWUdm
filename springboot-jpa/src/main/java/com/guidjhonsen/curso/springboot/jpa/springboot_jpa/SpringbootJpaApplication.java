package com.guidjhonsen.curso.springboot.jpa.springboot_jpa;

import java.lang.foreign.Linker.Option;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.guidjhonsen.curso.springboot.jpa.springboot_jpa.entities.Person;
import com.guidjhonsen.curso.springboot.jpa.springboot_jpa.repositories.PersonRepository;

@SpringBootApplication
public class SpringbootJpaApplication implements CommandLineRunner {
	@Autowired
	private PersonRepository personRepository;
	public static void main(String[] args) {
		SpringApplication.run(SpringbootJpaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		///findOne();
		/// 
		create();
	}

	public void create(){
		Person person = new Person(null, "Guido", 35, "Paco", "Java");
		personRepository.save(person);
		System.out.println("Persona creada con id: " + person.getId());
	}

	public void findOne(){
		//Person person = null;
		//Optional<Person> optionalPerson = personRepository.findById(1L);
		//if(optionalPerson.isPresent()){
		//	person = optionalPerson.get();
		//}
		////Person person = personRepository.findById(1L).orElseThrow(null);
		//System.out.println(person.getName() + " - " + person.getLastName() + " - " + person.getProgrammingLanguage());

		/*personRepository.findOne(1L).ifPresent(person -> {
			System.out.println(person.getName() + " - " + person.getLastName() + " - " + person.getProgrammingLanguage());
		});*/
		
		/*personRepository.findOneName("Pepe").ifPresent(person -> {
			System.out.println(person.getName() + " - " + person.getLastName() + " - " + person.getProgrammingLanguage());
		});
		*/

		/*personRepository.findOneLikeName("Pe").ifPresent(person -> {
			System.out.println(person.getName() + " - " + person.getLastName() + " - " + person.getProgrammingLanguage());
		});*/

		personRepository.findByNameContaining("Pe").ifPresent(person -> {
			System.out.println(person.getName() + " - " + person.getLastName() + " - " + person.getProgrammingLanguage());
		});
		
	}


	public void list(){
		//List<Person> persons = (List<Person>) personRepository.findAll();

		List<Person> persons = (List<Person>) personRepository.buscarByProgrammingLanguage("Java", "Andres");

		persons.stream().forEach(person -> {
			System.out.println(person.getName() + " - " + person.getLastName() + " - " + person.getProgrammingLanguage());
		});


		List<Object[]> personValues = personRepository.obtenerPersonData();
		personValues.stream().forEach(person -> {
			System.out.println(person[0] + " - " + person[1]);
		});
	}

}
