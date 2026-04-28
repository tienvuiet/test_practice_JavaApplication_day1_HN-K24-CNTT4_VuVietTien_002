package com.example.test.reponsitory;

import com.example.test.model.Artifact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IArtifactReponsitory extends JpaRepository<Artifact, Long> {
}
