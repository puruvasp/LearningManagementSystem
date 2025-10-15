package com.s2p.LearningManagementSystem.enums;

public enum EServiceProviderEndpoint
{
    EAuthenticationService(1),
    EProblemService(2);

    private final Integer serviceProviderEndpoint;
    EServiceProviderEndpoint(Integer serviceProviderEndpoint)
    {
        this.serviceProviderEndpoint = serviceProviderEndpoint;
    }

    public Integer getServiceProviderEndpoint()
    {
        return this.serviceProviderEndpoint;
    }


    // Features Endpoints
    static enum EAuthenticationAPI
    {
        REGISTER_USER(1),
        LOGIN_USER(2);

        private final Integer tsConfigNumber;
        EAuthenticationAPI(Integer tsConfigNumber)
        {
            this.tsConfigNumber = tsConfigNumber;
        }

        public Integer getTsConfigNumber()
        {
            return tsConfigNumber;
        }
    }

    static enum EProblemAPIEndpoints
    {
        CREATE_PROBLEM(1),
        GET_PROBLEM(2),
        UPDATE_PROBLEM(3),
        DELETE_PROBLEM(4);

        private final Integer tsConfigNumber;
        EProblemAPIEndpoints(Integer tsConfigNumber)
        {
            this.tsConfigNumber = tsConfigNumber;
        }

        public Integer getTsConfigNumber()
        {
            return tsConfigNumber;
        }
    }

}
