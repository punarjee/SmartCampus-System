package com.smartcampus.exception;

import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;
import java.util.Map;

@Provider
public class SensorUnavailableMapper implements ExceptionMapper<SensorUnavailableException> {

    @Override
    public Response toResponse(SensorUnavailableException ex) {


        return Response.status(403)
        .entity(Map.of(
                "status", 403,
                "error", "Forbidden",
                "message", ex.getMessage()
        ))
        .build();
    }
}