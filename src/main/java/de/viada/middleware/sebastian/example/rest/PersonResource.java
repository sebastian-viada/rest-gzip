package de.viada.middleware.sebastian.example.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("person")
public class PersonResource {

	private Logger logDog = LoggerFactory.getLogger(this.getClass());

	@Inject
	private PersonManager personManager;

	@GET
	@Produces({ MediaType.APPLICATION_JSON })
	public Person getPersonEndpoint() {
		logDog.debug("Audience endpoint called");
		return personManager.getPerson();
	}

	@PUT
	@POST
	@PATCH
	@Consumes({ MediaType.APPLICATION_JSON })
	@Produces({ MediaType.APPLICATION_JSON })
	public Person setPerson(Person person) {
		logDog.debug("Person set name called");
		return personManager.setPerson(person.getName());
	}

}