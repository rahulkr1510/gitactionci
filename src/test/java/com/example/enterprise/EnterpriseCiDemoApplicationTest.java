package com.example.enterprise;

import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.springframework.boot.SpringApplication;

import static org.mockito.Mockito.mockStatic;

class EnterpriseCiDemoApplicationTest {

    @Test
    void startsSpringApplicationWithCommandLineArguments() {
        String[] args = {"--server.port=0"};

        try (MockedStatic<SpringApplication> springApplication = mockStatic(SpringApplication.class)) {
            EnterpriseCiDemoApplication.main(args);

            springApplication.verify(
                    () -> SpringApplication.run(EnterpriseCiDemoApplication.class, args)
            );
        }
    }
}
