package com.bootcamp.micro.bootcamp.infraestructure.adapters.r2dbc.mapper;

import com.bootcamp.micro.bootcamp.domain.model.BootcampModel;
import com.bootcamp.micro.bootcamp.infraestructure.adapters.r2dbc.entity.BootcampEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BootcampEntityMapper {
    BootcampEntity toEntity(BootcampModel model);

    @InheritInverseConfiguration
    BootcampModel toModel(BootcampEntity entity);
}
