package com.smartcampus.config;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

import java.util.HashSet;
import java.util.Set;

import com.smartcampus.resource.*;
import com.smartcampus.exception.*;
import com.smartcampus.filter.LoggingFilter;

@ApplicationPath("/api/v1")
public class ApplicationConfig extends Application {

    @Override
    public Set<Class<?>> getClasses() {

        Set<Class<?>> resources = new HashSet<>();

        // Resources
        resources.add(RoomResource.class);
        resources.add(SensorResource.class);
        resources.add(DiscoveryResource.class);

        // Filter
        resources.add(LoggingFilter.class);

        // Exception Mappers (VERY IMPORTANT)
        resources.add(RoomNotEmptyMapper.class);
        resources.add(LinkedResourceMapper.class);
        resources.add(SensorUnavailableMapper.class);
        resources.add(GlobalExceptionMapper.class);

        return resources;
    }
}