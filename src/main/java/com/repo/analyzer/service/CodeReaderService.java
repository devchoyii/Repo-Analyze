package com.repo.analyzer.service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class CodeReaderService {
    
    public List<Path> findJavaFiles(String repoPath) {
        try {
            return Files.walk(Paths.get(repoPath))
                    .filter(Files::isRegularFile)
                    .filter(path -> path.toString().endsWith(".java"))
                    .limit(3)
                    .toList();

        } catch (Exception e) {
            throw new RuntimeException("Falied to read repo files", e);
        }
    }

    public String readCode(List<Path> files) {
        StringBuilder sb = new StringBuilder();

        for(Path file : files) {
            try {
                sb.append("File: ").append(file.getFileName()).append("\n");
                sb.append(Files.readString(file));
                sb.append("\n\n");

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        return sb.toString();
    }
}
