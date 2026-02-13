package com.ads3.alunos;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "alunos")
@Getter
@Setter
public class AlunosEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String name;

  private String matricula;

  public AlunosEntity() {

  }

  public AlunosEntity(String nome, String matricula) {
    this.name = nome;
    this.matricula = matricula;
  }
}
