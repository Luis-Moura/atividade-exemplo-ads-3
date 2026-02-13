package com.ads3.alunos.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResponseDto {
  private Long id;
  private String name;
  private String matricula;

  public ResponseDto(Long id, String name, String matricula) {
    this.id = id;
    this.name = name;
    this.matricula = matricula;
  }
}
