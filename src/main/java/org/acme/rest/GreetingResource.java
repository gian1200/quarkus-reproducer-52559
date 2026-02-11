package org.acme.rest;

import org.acme.rest.client.DummyClient;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/hello")
public class GreetingResource {

	@RestClient
	DummyClient dummyClient;

	@GET
	@Produces(MediaType.TEXT_PLAIN)
	public String hello() {
		return dummyClient.getGreeting();
	}

}
