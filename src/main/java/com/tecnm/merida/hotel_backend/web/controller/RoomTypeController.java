package com.tecnm.merida.hotel_backend.web.controller;

import com.tecnm.merida.hotel_backend.domain.RoomType;
import com.tecnm.merida.hotel_backend.domain.service.RoomTypeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/room-types")
@Tag(name = "RoomType", description = "Manage your room types")
@SecurityRequirement(name = "BearerAuth")
public class RoomTypeController {

    @Autowired
    private RoomTypeService roomTypeService;

    @GetMapping("")
    @Operation(summary = "Get all room types", description = "Return a list of all available room types")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of room types")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<RoomType>> getAll() {
        return new ResponseEntity<>(roomTypeService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get room type by ID", description = "Return a room type by its ID if it exists")
    @ApiResponse(responseCode = "200", description = "Room type found")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "404", description = "Room type not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<RoomType> getRoomType(
            @Parameter(description = "ID of the room type to be retrieved", example = "1", required = true)
            @PathVariable("id") int roomTypeId) {
        return roomTypeService.getRoomType(roomTypeId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("")
    @Operation(
            summary = "Create a new room type",
            description = "Register a new room type and return it",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Example RoomType",
                                    value = """
                                            {
                                               "roomType" : "Suite Presidencial",
                                               "active" : true
                                            }
                                            """
                            )
                    )
            )
    )
    @ApiResponse(responseCode = "201", description = "Room type created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid room type data")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<RoomType> save(@RequestBody RoomType roomType) {
        return new ResponseEntity<>(roomTypeService.save(roomType), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update an existing room type",
            description = "Updates a room type by its ID if it exists",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Update RoomType",
                                    value = """
                                            {
                                               "roomType" : "Suite Ejecutiva",
                                               "active" : true
                                            }
                                            """
                            )
                    )
            )
    )
    @ApiResponse(responseCode = "200", description = "Room type updated successfully")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "404", description = "Room type not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<RoomType> update(
            @Parameter(description = "ID of the room type to update", example = "1", required = true)
            @PathVariable("id") int roomTypeId,
            @RequestBody RoomType roomType) {
        return roomTypeService.update(roomTypeId, roomType)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a room type by ID", description = "Deletes a room type if it exists")
    @ApiResponse(responseCode = "200", description = "Room type deleted successfully")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "404", description = "Room type not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID of the room type to delete", example = "1", required = true)
            @PathVariable("id") int roomTypeId) {
        if (roomTypeService.delete(roomTypeId)) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
