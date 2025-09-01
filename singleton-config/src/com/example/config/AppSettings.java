package com.example.config;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Thread-safe singleton with lazy initialization, reflection protection, and serialization safety.
 */
public class AppSettings implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private static volatile AppSettings instance;
    private static final Object lock = new Object();
    
    private final Properties props = new Properties();

    private AppSettings() {
        if (instance != null) {
            throw new RuntimeException("Cannot create another instance of singleton AppSettings");
        }
    }

    public static AppSettings getInstance() {
        if (instance == null) {
            synchronized (lock) {
                if (instance == null) {
                    instance = new AppSettings();
                }
            }
        }
        return instance;
    }

    public void loadFromFile(Path file) {
        try (InputStream in = Files.newInputStream(file)) {
            props.load(in);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public String get(String key) {
        return props.getProperty(key);
    }
    
    private Object readResolve() {
        return getInstance();
    }
}
