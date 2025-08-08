package tech.clavem303.resources;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import tech.clavem303.DTOs.UserDTO;
import tech.clavem303.services.UserService;

import java.util.List;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserResource {

    @Inject
    UserService userService;

    @GET
    public List<UserDTO> getUsers() {
        return userService.getAllUsers();
    }

    @POST
    public UserDTO createUser(UserDTO userDTO) {
        return userService.createUser(userDTO);
    }

}
