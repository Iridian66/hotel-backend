package com.tecnm.merida.hotel_backend.web.controller;

import com.tecnm.merida.hotel_backend.domain.Room;
import com.tecnm.merida.hotel_backend.domain.service.RoomService;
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
@RequestMapping("/rooms")
@SecurityRequirement(name = "BearerAuth")
public class RoomController {

    @Autowired
    private RoomService roomService;

    @GetMapping("")
    @Operation(summary = "Get all rooms", description = "Return a list of all available rooms")
    @ApiResponse(responseCode = "200", description = "Successful retrieval of rooms")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Room>> getAll() {
        return new ResponseEntity<>(roomService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get room by ID", description = "Return a room by its ID if it exists")
    @ApiResponse(responseCode = "200", description = "Room found")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "404", description = "Room not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Room> getRoom(
            @Parameter(description = "ID of the room to be retrieved", example = "1", required = true)
            @PathVariable("id") int roomId) {
        return roomService.getRoom(roomId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/room-type/{roomTypeId}")
    @Operation(summary = "Get rooms by room type", description = "Return all rooms in a specific room type")
    @ApiResponse(responseCode = "200", description = "Room(s) found in the room type")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "404", description = "Room(s) not found in the room type")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<List<Room>> getByRoomType(
            @Parameter(description = "Room Type ID", example = "1", required = true)
            @PathVariable int roomTypeId) {
        return roomService.getByRoomType(roomTypeId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("")
    @Operation(
            summary = "Create a new room",
            description = "Register a new room and return it",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "New room",
                                    summary = "Create a room with all required fields",
                                    value = """
                    {
                        "name": "Habitacion 104 Vista al Mar",
                        "roomTypeId": 1,
                        "roomNumber": "HAB-104",
                        "price": 1500.00,
                        "capacity": 2,
                        "availability": 1,
                        "active": true
                    }
                                            """
                            )
                    )
            )
    )
    @ApiResponse(responseCode = "201", description = "Room created successfully")
    @ApiResponse(responseCode = "400", description = "Invalid room data")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "409", description = "Room conflict")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Room> save(@RequestBody Room room) {
        return new ResponseEntity<>(roomService.save(room), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update an existing room",
            description = "Updates a room by its ID if it exists",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Update Room",
                                    value = """
                                            {
                                               "name" : "Habitacion 101 Deluxe",
                                               "roomTypeId" : 1,
                                               "price" : 1800,
                                               "capacity" : 3,
                                               "availability": 5,
                                               "active" : true
                                            }
                                            """
                            )
                    )
            )
    )
    @ApiResponse(responseCode = "200", description = "Room updated successfully")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "404", description = "Room not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Room> update(
            @Parameter(description = "ID of the room to update", example = "1", required = true)
            @PathVariable("id") int roomId,
            @RequestBody Room room) {
        return roomService.update(roomId, room)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a room by ID", description = "Deletes a room if it exists")
    @ApiResponse(responseCode = "200", description = "Room deleted successfully")
    @ApiResponse(responseCode = "400", description = "Invalid room ID")
    @ApiResponse(responseCode = "401", description = "Unauthorized")
    @ApiResponse(responseCode = "403", description = "Forbidden")
    @ApiResponse(responseCode = "404", description = "Room not found")
    @ApiResponse(responseCode = "500", description = "Internal server error")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID of the room to delete", example = "1", required = true)
            @PathVariable("id") int roomId) {
        if (roomService.delete(roomId)) {
            return ResponseEntity.ok().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
