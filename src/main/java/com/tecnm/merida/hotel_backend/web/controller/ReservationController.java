
package com.tecnm.merida.hotel_backend.web.controller;

import com.tecnm.merida.hotel_backend.domain.Reservation;
import com.tecnm.merida.hotel_backend.domain.service.ReservationService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.parameters.RequestBody;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@SecurityRequirement(name = "BearerAuth")
@RequestMapping("/reservations")
@Tag(
        name = "Reservation",
        description = "Manage hotel reservations"
)
public class ReservationController {

    @Autowired
    private ReservationService reservationService;

    @GetMapping
    @Operation(
            summary = "Get all reservations",
            description = "Returns all registered hotel reservations with their rooms."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Reservations retrieved successfully"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required"
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Access forbidden"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })
    public ResponseEntity<List<Reservation>> getAll() {

        return ResponseEntity.ok(
                reservationService.getAll()
        );
    }

    @GetMapping("/guest/{guestId}")
    @Operation(
            summary = "Get reservations by guest ID",
            description = "Returns all reservations made by a specific guest."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Reservations retrieved successfully"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required"
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Access forbidden"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Guest or reservations not found"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })
    public ResponseEntity<List<Reservation>> getByGuest(

            @Parameter(
                    description = "Guest identification",
                    example = "CURP001",
                    required = true
            )
            @PathVariable("guestId") String guestId

    ) {

        return reservationService.getByGuest(guestId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(
            summary = "Create a new reservation",
            description = "Creates a reservation and its room details in a single transaction.",
            requestBody = @RequestBody(
                    required = true,
                    description = "Reservation information including its room details.",
                    content = @Content(
                            examples = {
                                    @ExampleObject(
                                            name = "Master-detail reservation",
                                            summary = "Reservation with two rooms",
                                            value = """
                        {
                            "guestId": "CURP001",
                            "date": "2026-11-30T10:00:00",
                            "paymentMethod": "TARJETA",
                            "comment": "Reservation for family",
                            "state": "P",
                            "items": [
                                {
                                    "roomId": 1,
                                    "nights": 2,
                                    "total": 2400.00,
                                    "active": true
                                },
                                {
                                    "roomId": 2,
                                    "nights": 1,
                                    "total": 2100.00,
                                    "active": true
                                }
                            ]
                        }
                        """
                                    )
                            }
                    )
            )
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Reservation created successfully"
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Invalid reservation information"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Authentication required"
            ),
            @ApiResponse(
                    responseCode = "403",
                    description = "Access forbidden"
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Guest or room not found"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Internal server error"
            )
    })
    public ResponseEntity<Reservation> save(

            @org.springframework.web.bind.annotation.RequestBody
            Reservation reservation

    ) {

        Reservation savedReservation =
                reservationService.save(reservation);

        return new ResponseEntity<>(
                savedReservation,
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update an existing reservation",
            description = "Updates a reservation and its room details by ID."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Reservation updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid reservation information"),
            @ApiResponse(responseCode = "401", description = "Authentication required"),
            @ApiResponse(responseCode = "403", description = "Access forbidden"),
            @ApiResponse(responseCode = "404", description = "Reservation not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<Reservation> update(

            @Parameter(
                    description = "ID of the reservation to update",
                    example = "1",
                    required = true
            )
            @PathVariable("id") int reservationId,

            @org.springframework.web.bind.annotation.RequestBody
            Reservation reservation

    ) {

        return reservationService.update(reservationId, reservation)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete a reservation by ID",
            description = "Deletes an existing reservation and its associated details."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Reservation deleted successfully"),
            @ApiResponse(responseCode = "401", description = "Authentication required"),
            @ApiResponse(responseCode = "403", description = "Access forbidden"),
            @ApiResponse(responseCode = "404", description = "Reservation not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    public ResponseEntity<Void> delete(
            @Parameter(
                    description = "ID of the reservation to delete",
                    example = "1",
                    required = true
            )
            @PathVariable("id") int reservationId
    ) {
        if (reservationService.delete(reservationId)) {
            return ResponseEntity.ok().build();
        }

        return ResponseEntity.notFound().build();
    }


}
