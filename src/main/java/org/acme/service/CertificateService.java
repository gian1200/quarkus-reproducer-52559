package org.acme.service;

import java.util.Base64;

import org.acme.rest.client.DummyClient;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import io.quarkus.logging.Log;
import io.quarkus.tls.runtime.KeyStoreAndKeyCertOptions;
import io.quarkus.tls.runtime.KeyStoreProvider;
import io.smallrye.common.annotation.Identifier;
import io.vertx.core.Vertx;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.net.PemKeyCertOptions;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
@Identifier("CertificateService")
public class CertificateService implements KeyStoreProvider {

	@Inject
	SecretsManagerService secretsManagerService;

	@RestClient
	DummyClient dummyClient;

	@ConfigProperty(name = "reproducer.cert")
	String cert;

	@ConfigProperty(name = "reproducer.key")
	String key;

	@Override
	public KeyStoreAndKeyCertOptions getKeyStore(Vertx vertx) {
		try {
			// If this line is commented, then the app starts up correctly
			Log.info(dummyClient.getGreeting().substring(0, 30));
			var options = new PemKeyCertOptions()
					.addCertValue(Buffer.buffer(Base64.getDecoder().decode(cert)))
					.addKeyValue(Buffer.buffer(Base64.getDecoder().decode(key)));
			var keyStore = options
					.loadKeyStore(vertx);
			return new KeyStoreAndKeyCertOptions(keyStore, options);
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}

}
