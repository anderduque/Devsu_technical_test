package com.technicaltest.runners;

import com.intuit.karate.junit5.Karate;

public class ApiRunner {

    @Karate.Test
    Karate testPetStoreUserApi() {
        return Karate.run("classpath:features/petstore_user_api.feature");
    }
}
