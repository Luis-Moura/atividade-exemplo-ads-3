package com.ads3.alunos;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ads3.alunos.dtos.RequestDto;
import com.ads3.alunos.dtos.ResponseDto;

@RestController
@RequestMapping("/")
public class AlunosController {

  private final AlunosService alunosService;

  public AlunosController(AlunosService alunosService) {
    this.alunosService = alunosService;
  }

  @PostMapping("/alunos")
  public ResponseEntity<ResponseDto> createAluno(@RequestBody RequestDto requestDto) {
    ResponseDto responseDto = alunosService.createAluno(requestDto);

    return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
  }

  @GetMapping("/alunos")
  public ResponseEntity<List<ResponseDto>> getAllAlunos() {
    List<ResponseDto> responseDtos = alunosService.getAllAluno();

    return ResponseEntity.status(HttpStatus.OK).body(responseDtos);
  }

  @PutMapping("/alunos/{id}")
  public ResponseEntity<ResponseDto> updateAlunoById(
      @PathVariable Long id,
      @RequestBody RequestDto requestDto
  ) {
    ResponseDto responseDto = alunosService.updateAlunoById(id, requestDto);

    return ResponseEntity.status(HttpStatus.OK).body(responseDto);
  }
  
  @DeleteMapping("/alunos/{id}")
  public ResponseEntity<Void> deleteAlunoById(
    @PathVariable Long id
  ) {
    alunosService.deleteAlunoById(id);

    return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
  }
 }
