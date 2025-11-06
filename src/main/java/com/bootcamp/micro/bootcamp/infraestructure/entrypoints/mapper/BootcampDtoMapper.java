package com.bootcamp.micro.bootcamp.infraestructure.entrypoints.mapper;

import com.bootcamp.micro.bootcamp.domain.model.BootcampModel;
import com.bootcamp.micro.bootcamp.infraestructure.entrypoints.dto.request.BootcampRequestDto;
import com.bootcamp.micro.bootcamp.infraestructure.entrypoints.dto.response.BootcampResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BootcampDtoMapper {
    BootcampModel toModel(BootcampRequestDto requestDto);
    
    @Mapping(target = "releaseDate", expression = "java(model.getReleaseDate().toString())")
    BootcampResponseDto toResponseDto(BootcampModel model);
}