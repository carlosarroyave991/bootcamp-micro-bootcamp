package com.bootcamp.micro.bootcamp.infraestructure.entrypoints.dto.request;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
public class AssociateCapacitiesRequest {
    private Long bootcampId;
    private List<Long> capacityIds;
    
    public AssociateCapacitiesRequest(List<Long> capacityIds) {
        this.capacityIds = capacityIds;
    }

    public Long getBootcampId() {
        return bootcampId;
    }

    public void setBootcampId(Long bootcampId) {
        this.bootcampId = bootcampId;
    }

    public List<Long> getCapacityIds() {
        return capacityIds;
    }

    public void setCapacityIds(List<Long> capacityIds) {
        this.capacityIds = capacityIds;
    }
}
