package com.menulogger.service;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class LogService {

    private String filename;

    public LogService(String filename) {
        this.filename = filename;
    }

    public void save(String text) throws IOException {

        BufferedWriter writer =
                new BufferedWriter(new FileWriter(filename, true));

        writer.write(text);
        writer.newLine();
        writer.close();
    }
}
