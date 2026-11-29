package com.sdet.api.tests.base;

import com.sdet.api.clients.AuthClient;
import com.sdet.api.clients.BookingClient;
import com.sdet.api.config.ConfigFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeSuite;

public abstract class BaseTest {

    protected final Logger log = LogManager.getLogger(getClass());

    protected final AuthClient authClient = new AuthClient();
    protected final BookingClient bookingClient = new BookingClient();

    protected static String authToken;

    @BeforeSuite(alwaysRun = true)
    public void setupSuite() {
        log.info("Provisioning initial authorization token from: {}", ConfigFactory.getConfig().baseUrl());
        authToken = authClient.getToken(
                ConfigFactory.getConfig().authUsername(),
                ConfigFactory.getConfig().authPassword()
        );
        log.info("Authorization token acquired successfully.");
    }
}
