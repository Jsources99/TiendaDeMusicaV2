package com.tiendamusica.usuarios.Controller;

import com.tiendamusica.usuarios.Dto.RegisterRequest;
import com.tiendamusica.usuarios.Dto.UpdateUserRequest;
import com.tiendamusica.usuarios.Dto.UserResponse;
import com.tiendamusica.usuarios.Service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Tag(name = "Usuarios", description = "Gestión de usuarios")
public class UserController {

    private final UserService userService;

    @PostMapping
    @Operation(summary = "Crear usuario")
    public EntityModel<UserResponse> createUser(@Valid @RequestBody RegisterRequest request) {
        UserResponse user = userService.createUser(request);
        return EntityModel.of(user,
                linkTo(methodOn(UserController.class).getUserById(user.getId())).withSelfRel(),
                linkTo(methodOn(UserController.class).getAllUsers()).withRel("all-users"));
    }

    @GetMapping
    @Operation(summary = "Listar todos los usuarios")
    public CollectionModel<EntityModel<UserResponse>> getAllUsers() {
        List<EntityModel<UserResponse>> users = userService.getAllUsers().stream()
                .map(u -> EntityModel.of(u,
                        linkTo(methodOn(UserController.class).getUserById(u.getId())).withSelfRel()))
                .toList();
        return CollectionModel.of(users,
                linkTo(methodOn(UserController.class).getAllUsers()).withSelfRel());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener usuario por ID")
    public EntityModel<UserResponse> getUserById(@PathVariable Long id) {
        UserResponse user = userService.getUserById(id);
        return EntityModel.of(user,
                linkTo(methodOn(UserController.class).getUserById(id)).withSelfRel(),
                linkTo(methodOn(UserController.class).getAllUsers()).withRel("all-users"));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar usuario")
    public EntityModel<UserResponse> updateUser(@PathVariable Long id,
                                                 @Valid @RequestBody UpdateUserRequest request) {
        UserResponse user = userService.updateUser(id, request);
        return EntityModel.of(user,
                linkTo(methodOn(UserController.class).getUserById(id)).withSelfRel());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar usuario")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    @GetMapping("/username/{username}")
    @Operation(summary = "Buscar usuario por username")
    public UserResponse getByUsername(@PathVariable String username) {
        return userService.getByUsername(username);
    }
}
