package com.example.config;

import java.nio.file.Path;

/** Thin wrapper that uses the singleton properly. */
public class SettingsLoader {
    public AppSettings load(Path file) {
        AppSettings s = AppSettings.getInstance();
        s.loadFromFile(file);
        return s;
    }
}
