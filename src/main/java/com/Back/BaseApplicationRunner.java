package com.Back;

import io.sentry.Sentry;
import io.sentry.protocol.SentryId;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class BaseApplicationRunner implements ApplicationRunner {
    @Override
    public void run(ApplicationArguments args) throws Exception{
        SentryId sid = Sentry.captureMessage("Application started successfully!!");
        System.out.println("Captured message with Sentry ID: " + sid);
        try{
            throw new RuntimeException("Test exception for Sentry!");
        } catch (Exception e) {
            SentryId id = Sentry.captureException(e);
            System.out.println("Captured exception with Sentry ID: " + id);
        }
    }
}
