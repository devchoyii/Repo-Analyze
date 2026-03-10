package com.repo.analyzer.service;

import java.io.File;

import org.eclipse.jgit.api.Git;
import org.springframework.stereotype.Service;

@Service
public class GithubService {
    
    public String cloneRepo (String repoUrl) {
        try {
            File directory = new File("./repo/temp");

            if(directory.exists()) {
                deleteDirectory(directory);
            }
            directory.mkdirs();

            Git.cloneRepository()
                    .setURI(repoUrl)
                    .setDirectory(directory)
                    .setTimeout(120)
                    .call();
            return directory.getAbsolutePath();

        } catch (Exception e) {
            throw new RuntimeException("Repo clone failed", e);
        }
    }

    private void deleteDirectory(File file) {
        File[] contents = file.listFiles();

        if(contents != null) {
            for(File f : contents){
                deleteDirectory(f);
            }
        }

        file.delete();
    }
}
