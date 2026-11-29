package com.sdet.api.config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
    "system:properties",
    "system:env",
    "classpath:config/${env}.properties",
    "classpath:config/staging.properties"
})
public interface ApiConfig extends Config {

    @DefaultValue("staging")
    String env();

    @Key("base.url")
    @DefaultValue("https://restful-booker.herokuapp.com")
    String baseUrl();

    @Key("auth.username")
    @DefaultValue("admin")
    String authUsername();

    @Key("auth.password")
    @DefaultValue("password123")
    String authPassword();

    @Key("request.timeout")
    @DefaultValue("15000")
    int requestTimeout();
}
