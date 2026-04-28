package com.example.test.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ArtifactDTO {
    @NotBlank(message = "Bắt buộc nhập, không được để khoảng trắng")
    @Size(min = 5, max = 100, message = "Độ dài cho phép từ 5 đến 100 ký tự")
    private String name;
    @NotBlank(message = "Bắt buộc nhập, không được để khoảng trắng")
    private String origin;
    @NotNull(message = "Ngày không được để trống")
    @Past(message = "Không được là một ngày trong tương lai")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate date;
}
