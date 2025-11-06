package com.bootcamp.micro.bootcamp.infraestructure.entrypoints.dto.response;

import com.bootcamp.micro.bootcamp.domain.model.CapacityDetailModel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
public class CapacityBootcampResponse {
    private Long bootcampId;
    private List<CapacityDetailModel> capacities;

    public Long getBootcampId() {
        return bootcampId;
    }

    public void setBootcampId(Long bootcampId) {
        this.bootcampId = bootcampId;
    }

    public List<CapacityDetailModel> getCapacities() {
        return capacities;
    }

    public void setCapacities(List<CapacityDetailModel> capacities) {
        this.capacities = capacities;
    }
}