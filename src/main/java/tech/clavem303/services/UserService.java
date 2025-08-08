package tech.clavem303.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import tech.clavem303.DTOs.UserDTO;
import tech.clavem303.models.User;

import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class UserService {

    @Transactional
    public UserDTO createUser(UserDTO userDTO) {
        User user = new User(userDTO.name(), userDTO.email());
        user.persist();
        return new UserDTO(user.id, user.getName(), user.getEmail());
    }

    @Transactional
    public List<UserDTO> getAllUsers() {
               // Returns a list of all records from the User table in the database.
        return User.listAll()
                // Transforms the returned list (List<User>) into a Stream of objects.
                .stream()
                // For each Stream object (user), apply the function that transforms the User entity object into a DTO UserDTO.
                .map(user -> new UserDTO(
                        ((User) user).id,
                        ((User) user).getName(),
                        ((User) user).getEmail()))
                // Stream is converted back to a List<UserDTO> using the Collectors.toList() collector.
                .collect(Collectors.toList());
    }

}
