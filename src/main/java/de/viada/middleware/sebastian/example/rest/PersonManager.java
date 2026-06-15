package de.viada.middleware.sebastian.example.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class PersonManager {

	private Logger logDog = LoggerFactory.getLogger(this.getClass());

	private Person person;

	@PostConstruct
	public void readSystemProperty() {
		person = new Person("Anton");
		logDog.info("Person created, name is: " + person.getName());
	}

	public Person getPerson() {
		return person;
	}

	public Person setPerson(String name) {
		person.setName(name.trim());
		logDog.info("Name set to " + person.getName());
		return person;
	}

}
