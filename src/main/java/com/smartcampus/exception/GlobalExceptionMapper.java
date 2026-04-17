package com.smartcampus.exception;

import jakarta.ws.rs.NotAllowedException;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.Map;

@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Throwable> {

    @Override
    public Response toResponse(Throwable ex) {

        // 🔴 VERY IMPORTANT: let JAX-RS handle these
        if (ex instanceof NotFoundException || ex instanceof NotAllowedException) {
            return ((WebApplicationException) ex).getResponse();
        }

        // 🟢 only real unexpected errors become 500
        return Response.status(500)
                .entity(Map.of(
                        "status", 500,
                        "error", "Internal Server Error",
                        "message", "Something went wrong"
                ))
                .build();
    }
}

