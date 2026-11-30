package com.tecnm.merida.hotel_backend.web.controller;

import com.tecnm.merida.hotel_backend.domain.Guest;
import com.tecnm.merida.hotel_backend.domain.service.GuestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;

@RestController
@RequestMapping("/guests")
@SecurityRequirement(name = "BearerAuth")
public class GuestController {

    @Autowired
    private GuestService guestService;

    @GetMapping("")
    @Operation(summary = "Get all guests", description = "Return a list of all registered guests")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of guests")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Guest>> getAll() {
        return new ResponseEntity<>(guestService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get guest by ID", description = "Return a guest by its ID if it exists")
    @ApiResponse(responseCode = "200", description = "Guest found")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "404", description = "Guest not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Guest> getGuest(
            @Parameter(description = "ID of the guest to be retrieved", example = "1", required = true)
            @PathVariable("id") String guestId) {
        return guestService.getGuest(guestId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("")
    @Operation(
            summary = "Create a new guest",
            description = "Register a new guest and return it",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Example Guest",
                                    value = """
                                            {
                                               "guestId" : 101,
                                               "name" : "Juan",
                                               "lastName" : "Perez",
                                               "phone" : "9991234567",
                                               "address" : "Calle 60 #123, Merida",
                                               "email" : "juan.perez@example.com"
                                            }
                                            """
                            )
                    )
            )
    )
    @ApiResponse(responseCode = "201", description = "Guest created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid guest data")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Guest> save(@RequestBody Guest guest) {
        return new ResponseEntity<>(guestService.save(guest), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update an existing guest",
            description = "Updates a guest by its ID if it exists",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Update Guest",
                                    value = """
                                            {
                                               "name" : "Juan Carlos",
                                               "lastName" : "Perez Lopez",
                                               "phone" : "9997654321",
                                               "address" : "Calle 62 #456, Merida",
                                               "email" : "juancarlos@example.com"
                                            }
                                            """
                            )
                    )
            )
    )
    @ApiResponse(responseCode = "200", description = "Guest updated successfully")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "404", description = "Guest not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Guest> update(
            @Parameter(description = "ID of the guest to update", example = "101", required = true)
            @PathVariable("id") String guestId,
            @RequestBody Guest guest) {
        return guestService.update(guestId, guest)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a guest by ID", description = "Deletes a guest if it exists")
    @ApiResponse(responseCode = "200", description = "Guest deleted successfully")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "404", description = "Guest not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID of the guest to delete", example = "101", required = true)
            @PathVariable("id") String guestId) {
        if (guestService.delete(guestId)) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
