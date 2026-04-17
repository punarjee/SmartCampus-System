package com.smartcampus.resource;

import com.smartcampus.model.Sensor;
import com.smartcampus.model.SensorReading;
import com.smartcampus.store.DataStore;
import com.smartcampus.exception.LinkedResourceNotFoundException;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.util.*;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SensorReadingResource {

    private String sensorId;

    public SensorReadingResource(String sensorId) {
        this.sensorId = sensorId;
    }

    @GET
    public List<SensorReading> getReadings() {

        List<SensorReading> list = DataStore.readings.get(sensorId);

        if (list == null) {
            return new ArrayList<>();
        }

        return list;
    }

    @POST
    public Response addReading(SensorReading reading) {

        if (reading == null) {
            throw new BadRequestException("Reading is empty");
        }

        Sensor sensor = DataStore.sensors.get(sensorId);

        if (sensor == null) {
            throw new LinkedResourceNotFoundException("Sensor does not exist");
        }

        reading.setTimestamp(System.currentTimeMillis());

        DataStore.readings
                .computeIfAbsent(sensorId, k -> new ArrayList<>())
                .add(reading);

        sensor.setCurrentValue(reading.getValue());

        return Response.status(Response.Status.CREATED)
                .entity(reading)
                .build();
    }
}