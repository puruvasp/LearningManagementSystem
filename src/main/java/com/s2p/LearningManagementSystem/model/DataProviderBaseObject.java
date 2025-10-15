package com.s2p.LearningManagementSystem.model;

import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@MappedSuperclass
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DataProviderBaseObject
{
    private Long apiId;

    private String apiEndpoint;

    private String apiMethod;

    private String apiDescription;

    private Integer dataProviderId;

    private Integer serviceProviderId;
}
