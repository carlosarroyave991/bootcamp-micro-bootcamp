package com.bootcamp.micro.bootcamp.infraestructure.entrypoints.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
public class CapacityDetailResponseDto {
    private Long id;
    private String name;
    private Long bootcampId;
    private List<TechnologyResponseDto> technologies;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<TechnologyResponseDto> getTechnologies() {
        return technologies;
    }

    public void setTechnologies(List<TechnologyResponseDto> technologies) {
        this.technologies = technologies;
    }

    public Long getBootcampId() {
        return bootcampId;
    }

    public void setBootcampId(Long bootcampId) {
        this.bootcampId = bootcampId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}