package com.s2p.LearningManagementSystem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class APIEndPoint
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long apiId;

    @NotNull
    private String apiEndpoint;

    private String apiMethod;

    @NotNull
    private String apiDescription;

    @NotNull
    private Integer dataProviderId;

    @NotNull
    private Integer serviceProviderId;

    @NotNull
    private Boolean isAuthenticationRequired;
}
