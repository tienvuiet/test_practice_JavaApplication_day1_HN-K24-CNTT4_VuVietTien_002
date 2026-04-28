package com.example.test.controller;


import com.example.test.dto.ArtifactDTO;
import com.example.test.model.Artifact;
import com.example.test.service.IArtifactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class ArtifactController {
    private final IArtifactService artifactService;
    @GetMapping
    public String home(
            @RequestParam(name = "keyword", required = false) String keyword,
            Model model)
    {
        List<Artifact> result ;
        if (keyword == null || keyword.isEmpty()){
            result = artifactService.getAllArtifact();
        }else{
            result = artifactService.getAllArtifact().stream().filter(a -> a.getName().toLowerCase().contains(keyword.toLowerCase())).toList();
        }
         model.addAttribute("artifacts", result);
         return "home";
    }

    //add
    @GetMapping("/add-form-artifact")
    public String addFormArtifact(
            Model model
    ){
         model.addAttribute("artifactDTO", new ArtifactDTO());
         return "add-form-artifact";
    }
    @PostMapping("/add-artifact")
    public String addArtifact(
            @Valid @ModelAttribute(name = "artifactDTO") ArtifactDTO artifactDTO,
            BindingResult result,
            Model model
    ){
        if (result.hasErrors()){
            model.addAttribute("artifactDTO", artifactDTO);
            return "add-form-artifact";
        }
        Artifact artifact = new Artifact();
        artifact.setName(artifactDTO.getName());
        artifact.setOrigin(artifactDTO.getOrigin());
        artifact.setDate(artifactDTO.getDate());
        artifactService.save(artifact);
        return "redirect:/";
    }


    //edit
    @GetMapping("/edit-form-artifact/{id}")
    public String editFormArtifact(
            @PathVariable(name = "id") Long editID,
            Model model
    ){
        Artifact artifact = artifactService.getAllArtifact().stream()
                .filter(a -> a.getId().equals(editID))
                .findFirst().orElse(null);

        ArtifactDTO dto = new ArtifactDTO();
        dto.setName(artifact.getName());
        dto.setOrigin(artifact.getOrigin());
        dto.setDate(artifact.getDate());

        model.addAttribute("artifactDTO", dto);
        model.addAttribute("id", editID);

        return "edit-form-artifact";
    }
    @PostMapping("/edit-artifact/{id}")
    public String editArtifact(
            @Valid @ModelAttribute(name = "artifactDTO") ArtifactDTO artifactDTO,
            BindingResult result,
            @PathVariable(name = "id") Long editID,
            Model model

    ){
        if (result.hasErrors()){
            model.addAttribute("artifactDTO", artifactDTO);
            model.addAttribute("id", editID);
            return "edit-form-artifact";
        }
        for (Artifact a : artifactService.getAllArtifact()){
            if (a.getId().equals(editID)){
                a.setId(editID);
                a.setName(artifactDTO.getName());
                a.setOrigin(artifactDTO.getOrigin());
                a.setDate(artifactDTO.getDate());
                artifactService.save(a);
            }
        }
        return "redirect:/";
    }



    // delete
    @GetMapping("/delete/{id}")
    public String deleteArtifact(
            @PathVariable(name = "id") Long deleteId
    ){
        Artifact artifactDelete = artifactService.getAllArtifact().stream()
                        .filter(a -> a.getId().equals(deleteId)).findFirst().orElse(null);
        artifactService.delete(artifactDelete);
        return "redirect:/";
    }
}
