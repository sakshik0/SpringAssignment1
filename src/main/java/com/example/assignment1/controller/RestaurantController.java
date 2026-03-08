package com.example.assignment1.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// ╔══════════════════════════════════════════════════════════════════╗
// ║            ✏️  YOUR TASK: IMPLEMENT THIS FILE                   ║
// ║  Fill in the method bodies below. Do NOT change signatures.     ║
// ╚══════════════════════════════════════════════════════════════════╝

import com.example.assignment1.dto.RestaurantRequest;
import com.example.assignment1.exception.InvalidRequestException;
import com.example.assignment1.exception.ResourceNotFoundException;
import com.example.assignment1.model.Restaurant;
import com.example.assignment1.service.RestaurantService;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

    private final RestaurantService restaurantService;

    public RestaurantController(RestaurantService restaurantService) {
        this.restaurantService = restaurantService;
    }

    /**
     * TODO: POST /api/restaurants
     * Create a new restaurant.
     *
     * - Accept a RestaurantRequest from the request body (already done via @RequestBody).
     * - Call the service to create the restaurant.
     * - Return HTTP 201 (Created) with the created restaurant in the response body.
     *
     * Hint: ResponseEntity.status(HttpStatus.CREATED).body(createdRestaurant)
     */
    @PostMapping
    public ResponseEntity<Restaurant> createRestaurant(@RequestBody RestaurantRequest request) {
        // TODO: Implement this method
    	Restaurant restaurantcreated=restaurantService.createRestaurant(request);
    	try
    	{
    		return ResponseEntity.status(HttpStatus.CREATED).body(restaurantcreated);
    	}
    	catch(InvalidRequestException ex) {
    		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(restaurantcreated);
    	}
    }

    /**
     * TODO: GET /api/restaurants
     * Get all restaurants.
     *
     * - Call the service to get all restaurants.
     * - Return HTTP 200 (OK) with the list in the response body.
     *
     * Hint: ResponseEntity.ok(list)
     */
    @GetMapping
    public ResponseEntity<List<Restaurant>> getAllRestaurants() {
        // TODO: Implement this method
    	List<Restaurant> list=restaurantService.getAllRestaurants();
    	return ResponseEntity.ok(list);
    }

    /**
     * TODO: GET /api/restaurants/{id}
     * Get a restaurant by its ID.
     *
     * - The {id} is already extracted via @PathVariable.
     * - Call the service to get the restaurant.
     * - Return HTTP 200 with the restaurant.
     * - If not found, the service throws an exception → GlobalExceptionHandler handles it.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> getRestaurantById(@PathVariable("id") Long id) {
        // TODO: Implement this method
    	Restaurant finded=restaurantService.getRestaurantById(id);
    	return ResponseEntity.ok(finded);
    }

    /**
     * TODO: PUT /api/restaurants/{id}
     * Update an existing restaurant.
     *
     * - Extract id from path, request body already parsed.
     * - Call the service to update.
     * - Return HTTP 200 with the updated restaurant.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Restaurant> updateRestaurant(@PathVariable("id") Long id,
                                                       @RequestBody RestaurantRequest request) {
        // TODO: Implement this method
    	Restaurant restaurant=restaurantService.updateRestaurant(id,request);
    	try {
    		return ResponseEntity.ok(restaurant);
    	}
    	catch(Exception ex)
    	{
    		return ResponseEntity.noContent().build();
    	}
    }

    /**
     * TODO: DELETE /api/restaurants/{id}
     * Delete a restaurant.
     *
     * - Call the service to delete the restaurant.
     * - Return HTTP 204 (No Content) with an empty body.
     *
     * Hint: ResponseEntity.noContent().build()
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRestaurant(@PathVariable Long id) {
        // TODO: Implement this method
    	restaurantService.deleteRestaurant(id);	
        return ResponseEntity.noContent().build();
    }
}
