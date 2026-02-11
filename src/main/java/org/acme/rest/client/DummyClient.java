package org.acme.rest.client;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@RegisterRestClient(configKey = "dummy-api")
public interface DummyClient {

	@GET
	@Path("/")
	String getGreeting();

}
