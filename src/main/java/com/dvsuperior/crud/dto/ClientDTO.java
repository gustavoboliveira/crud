package com.dvsuperior.crud.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class ClientDTO {

        private Long id;

        @NotBlank(message = "O nome é obrigatório")
        private String name;

        private String cpf;

        private Double income;

        @PastOrPresent(message = "A data de nascimento deve ser no passado ou presente")
        private LocalDate birthDate;

        private Integer children;
}
