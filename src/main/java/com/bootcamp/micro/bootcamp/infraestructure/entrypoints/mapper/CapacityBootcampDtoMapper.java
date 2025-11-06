package com.bootcamp.micro.bootcamp.infraestructure.entrypoints.mapper;

import com.bootcamp.micro.bootcamp.domain.model.CapacityBootcampModel;
import com.bootcamp.micro.bootcamp.domain.model.CapacityDetailModel;
import com.bootcamp.micro.bootcamp.domain.model.TechnologyModel;
import com.bootcamp.micro.bootcamp.infraestructure.entrypoints.dto.response.CapacityBootcampResponseDto;
import com.bootcamp.micro.bootcamp.infraestructure.entrypoints.dto.response.CapacityDetailResponseDto;
import com.bootcamp.micro.bootcamp.infraestructure.entrypoints.dto.response.TechnologyResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CapacityBootcampDtoMapper {

    CapacityBootcampResponseDto toResponseDto(CapacityBootcampModel model);
    
    CapacityDetailResponseDto toCapacityDetailDto(CapacityDetailModel model);
    
    TechnologyResponseDto toTechnologyDto(TechnologyModel model);
}