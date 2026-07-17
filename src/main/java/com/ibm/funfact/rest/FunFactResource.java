package com.ibm.funfact.rest;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import io.smallrye.common.annotation.RunOnVirtualThread;

import com.ibm.funfact.ai.FunFactService;

@Path("/fun-facts")
@Produces(MediaType.APPLICATION_JSON)
@RunOnVirtualThread
class FunFactResource {

    private final FunFactService funFactService;

    FunFactResource(FunFactService funFactService) {
        this.funFactService = funFactService;
    }

    @GET
    @Path("/{fruitName}")
    public FunFactResponse getFunFact(@PathParam("fruitName") String fruitName) {
        var funFact = funFactService.getFunFact(fruitName);
        return new FunFactResponse(fruitName, funFact);
    }
}
