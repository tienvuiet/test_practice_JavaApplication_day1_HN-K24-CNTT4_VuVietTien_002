package com.example.test.service.impl;

import com.example.test.model.Artifact;
import com.example.test.reponsitory.IArtifactReponsitory;
import com.example.test.service.IArtifactService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ArtifactServiceImpl implements IArtifactService {
    private final IArtifactReponsitory artifactReponsitory;

    @Override
    public List<Artifact> getAllArtifact() {
        return artifactReponsitory.findAll();
    }

    @Override
    public void save(Artifact artifact) {
        artifactReponsitory.save(artifact);
    }

    @Override
    public void delete(Artifact artifact) {
        artifactReponsitory.delete(artifact);
    }
}
