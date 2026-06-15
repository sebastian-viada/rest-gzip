package de.viada.middleware.sebastian.example.rest;

import java.io.Serializable;

public class Person implements Serializable {

	private static final long serialVersionUID = -8623365067005347584L;
	private String name;

	public Person() {
	}

	public Person(String name) {
		this.name = name;
	}

	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
