# code-with-quarkus

If `Log.info(dummyClient.getGreeting().substring(0, 30));` is commented on `org.acme.service.CertificateService`, then the app loads fine.
If not, the app fails during startup.