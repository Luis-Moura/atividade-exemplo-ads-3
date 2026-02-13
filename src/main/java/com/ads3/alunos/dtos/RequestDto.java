package com.ads3.alunos.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RequestDto {
  private String name;
  private String matricula;

  public RequestDto(String name, String matricula) {

    if (name == null || name.isEmpty()) {
      throw new IllegalArgumentException("Name cannot be null or empty");
    }

    if (matricula == null || matricula.isEmpty()) {
      throw new IllegalArgumentException("Matricula cannot be null or empty");
    }

    this.name = name;
    this.matricula = matricula;
  }
}
