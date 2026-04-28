package com.example.test.service;

import com.example.test.model.Artifact;

import java.util.List;

public interface IArtifactService {
    List<Artifact> getAllArtifact();
    void save(Artifact artifact);
    void delete(Artifact artifact);
}
