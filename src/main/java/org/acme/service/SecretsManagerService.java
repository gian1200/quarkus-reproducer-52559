package org.acme.service;

import org.acme.rest.client.DummyClient;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class SecretsManagerService {

	@RestClient
	DummyClient dummyClient;

	public String getGreeting() {
		return dummyClient.getGreeting();
	}

}
