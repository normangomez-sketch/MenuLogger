package com.menulogger.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TimeService {

    private DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public String getNow() {
        return LocalDateTime.now().format(formatter);
    }
}
