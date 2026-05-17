package com.example.add.common.time;

import java.time.Instant;

import org.springframework.stereotype.Component;

@Component
public class SystemClock {

    public Instant now() {
        return Instant.now();
    }
}
