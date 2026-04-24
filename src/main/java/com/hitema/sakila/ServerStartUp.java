package com.hitema.sakila;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ServerStartUp {
    private final LocalDateTime serverStartTime = LocalDateTime.now();
    public LocalDateTime getStartUpTime(){
        return serverStartTime;
    }
}
