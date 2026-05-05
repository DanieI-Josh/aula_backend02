package com.example.aula_backend02.mapper;

import com.example.aula_backend02.dto.PessoaDto;
import com.example.aula_backend02.model.Pessoa;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import com.example.aula_backend02.dto.PessoaDto;
import com.example.aula_backend02.model.Pessoa;
import com.example.aula_backend02.service.PessoaService;
 
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Mapper
public interface PessoaMapper {

    PessoaMapper INSTANCE = Mappers.getMapper(PessoaMapper.class);

    PessoaDto toDto(Pessoa p);

    Pessoa toModel(PessoaDto p);
}