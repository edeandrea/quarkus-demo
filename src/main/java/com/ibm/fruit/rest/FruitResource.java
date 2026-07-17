package com.ibm.fruit.rest;

import java.util.List;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import io.smallrye.common.annotation.RunOnVirtualThread;

import com.ibm.fruit.domain.Fruit;
import com.ibm.fruit.persistence.FruitRepository;

@Path("/fruits")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RunOnVirtualThread
class FruitResource {

    private final FruitRepository fruitRepository;

    FruitResource(FruitRepository fruitRepository) {
        this.fruitRepository = fruitRepository;
    }

    @GET
    public List<Fruit> getAll() {
        return fruitRepository.listAll();
    }

    @POST
    @Transactional
    public Response create(@Valid Fruit fruit, @Context UriInfo uriInfo) {
        fruitRepository.persist(fruit);
        return Response.created(
          uriInfo.getAbsolutePathBuilder()
                 .path(fruit.getName()).build())
                       .build();
    }

    @GET
    @Path("/{name}")
    public Fruit getByName(@PathParam("name") String name) {
        return fruitRepository.findByName(name)
                .orElseThrow(() -> new NotFoundException("Fruit not found: " + name));
    }
}
