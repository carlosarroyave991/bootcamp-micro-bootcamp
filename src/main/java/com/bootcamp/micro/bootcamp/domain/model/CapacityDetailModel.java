package com.bootcamp.micro.bootcamp.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
public class CapacityDetailModel {
    private Long id;
    private String name;
    private Long bootcampId;
    private List<TechnologyModel> technologies;

    public List<TechnologyModel> getTechnologies() {
        return technologies;
    }

    public void setTechnologies(List<TechnologyModel> technologies) {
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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}