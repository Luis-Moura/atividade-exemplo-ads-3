package com.ads3.alunos;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ads3.alunos.dtos.RequestDto;
import com.ads3.alunos.dtos.ResponseDto;

@Service
public class AlunosService {
  private final AlunosRepository alunosRepository;

  public AlunosService(AlunosRepository alunosRepository) {
    this.alunosRepository = alunosRepository;
  }

  public ResponseDto createAluno(RequestDto requestDto) {

    AlunosEntity aluno = new AlunosEntity(
        requestDto.getName(),
        requestDto.getMatricula());

    AlunosEntity savedAluno = alunosRepository.save(aluno);

    ResponseDto responseDto = new ResponseDto(
        savedAluno.getId(),
        savedAluno.getName(),
        savedAluno.getMatricula());

    return responseDto;
  }
  
  public List<ResponseDto> getAllAluno() {
    List<AlunosEntity> alunos = alunosRepository.findAll();

    List<ResponseDto> responseDtos = alunos.stream()
        .map(aluno -> new ResponseDto(
            aluno.getId(),
            aluno.getName(),
            aluno.getMatricula()))
        .toList();

    return responseDtos;
  }
  
  public ResponseDto updateAlunoById(Long id, RequestDto requestDto) {
    AlunosEntity existingAluno = alunosRepository.findById(id).orElseThrow(
        () -> new RuntimeException("Aluno not found"));

    existingAluno.setName(requestDto.getName());
    existingAluno.setMatricula(requestDto.getMatricula());

    AlunosEntity updatedAluno = alunosRepository.save(existingAluno);

    ResponseDto responseDto = new ResponseDto(
        updatedAluno.getId(),
        updatedAluno.getName(),
        updatedAluno.getMatricula());

    return responseDto;
  }
  
  public void deleteAlunoById(Long id) {
    AlunosEntity existingAluno = alunosRepository.findById(id).orElseThrow(
        () -> new RuntimeException("Aluno not found"));

    alunosRepository.delete(existingAluno);
  }
}
