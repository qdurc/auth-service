package com.bank.resource;

import com.bank.dto.LoginRequest;
import com.bank.dto.RegisterUserRequest;
import com.bank.service.AuthService;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/auth")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class AuthResource {
    
    @Inject
    AuthService authService;

    @POST
    @Path("/registerUser")
    public Response register(@Valid RegisterUserRequest request) {
        authService.register(request);

        return Response.status(Response.Status.CREATED)
            .entity("User registered successfully")
            .build();
    }

    @GET
    @Path("/users/{username}")
    public Response getByUserName(@PathParam("username") String username) {
        return Response.ok(authService.getByUserName(username)).build();
    }

    @GET
    @Path("/getAllUsers")
    public Response getAllUsers() {
        return Response.ok(authService.getAllUsers()).build();
    }

    @POST
    @Path("/login")
    public Response login(@Valid LoginRequest request){
        return Response.ok(authService.login(request)).build();
    }
}