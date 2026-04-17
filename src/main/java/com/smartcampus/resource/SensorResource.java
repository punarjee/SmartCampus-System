package com.smartcampus.resource;

import com.smartcampus.model.Room;
import com.smartcampus.model.Sensor;
import com.smartcampus.store.DataStore;
import com.smartcampus.exception.LinkedResourceNotFoundException;
import com.smartcampus.exception.SensorUnavailableException;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.*;

import java.util.List;
import java.util.stream.Collectors;

@Path("/sensors")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SensorResource {

    @GET
    public List<Sensor> getSensors(@QueryParam("type") String type) {

        if (type == null) {
            return DataStore.sensors.values().stream().toList();
        }

        return DataStore.sensors.values()
                .stream()
                .filter(s -> s.getType().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }

    @POST
public Response addSensor(Sensor sensor) {

    if (sensor == null) {
        throw new BadRequestException("Sensor is empty");
    }

    if ("restricted".equalsIgnoreCase(sensor.getType())) {
        throw new SensorUnavailableException("Sensor type is restricted (403)");
    }

    Room room = DataStore.rooms.get(sensor.getRoomId());

    if (room == null) {
        throw new LinkedResourceNotFoundException("Room does not exist");
    }

    DataStore.sensors.put(sensor.getId(), sensor);
    room.getSensorIds().add(sensor.getId());

    return Response.status(Response.Status.CREATED)
            .entity(sensor)
            .build();
}

    @GET
    @Path("/{id}")
    public Sensor getSensor(@PathParam("id") String id) {

        Sensor sensor = DataStore.sensors.get(id);

        if (sensor == null) {
            throw new LinkedResourceNotFoundException("Sensor not found");
        }

        return sensor;
    }

    @DELETE
    @Path("/{id}")
    public Response deleteSensor(@PathParam("id") String id) {

        Sensor sensor = DataStore.sensors.get(id);

        if (sensor == null) {
            throw new LinkedResourceNotFoundException("Sensor not found");
        }

        Room room = DataStore.rooms.get(sensor.getRoomId());

        if (room != null) {
            room.getSensorIds().remove(id);
        }

        DataStore.sensors.remove(id);

        return Response.ok("Sensor deleted").build();
    }

    @Path("/{sensorId}/readings")
    public SensorReadingResource getReadingResource(@PathParam("sensorId") String sensorId) {
        return new SensorReadingResource(sensorId);
    }
}