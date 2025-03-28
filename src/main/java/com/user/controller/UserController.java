package com.user.controller;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.user.entity.User;
import com.user.exception.EmptyException;
import com.user.service.UserService;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;

@RestController
@RequestMapping("/users")
public class UserController {
	@Autowired
	private UserService userService;
	Logger logger=LoggerFactory.getLogger(UserController.class);
	@PostMapping
	public ResponseEntity<User> createUser(@RequestBody User user){
		if(user!=null) {
		return ResponseEntity.status(HttpStatus.CREATED).body(userService.create(user));
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(user);
	}
		@GetMapping("/{userId}")
		@CircuitBreaker(name = "ratingHotelBreaker",fallbackMethod = "ratingHotelFallback")
		@Retry(name="ratingHotelService", fallbackMethod ="ratingHotelRetry")
		@RateLimiter(name="ratingHotelLimiter",fallbackMethod = "ratingHotelLimiter")
		public ResponseEntity<User> getUserById(@PathVariable String userId){
		if(userId==null &&  " ".equals(userId)) {
			throw new EmptyException();
		}
		return ResponseEntity.status(HttpStatus.OK).body(userService.get(userId));
	    }
		//creating Retry method for circuit breaker
		public ResponseEntity<String> ratingHotelRetry(String userId, Exception ex) {
			logger.info("retry is executed {}", ex.getMessage());
			System.out.println("retry is executed");
			return new ResponseEntity<String>("Please Retry after some time", HttpStatus.BAD_REQUEST);
		}
        //creating limiter method for Rate Limiter breaker
		public ResponseEntity<String> ratingHotelLimiter(String userId, Exception ex) {
			logger.info("limiter is executed {}", ex.getMessage());
			System.out.println("limiter is executed");
			return new ResponseEntity<String>("Please try after some time", HttpStatus.BAD_REQUEST);
		}
		//creating fallback method for circuit breaker
		int retryCount=1;
		public ResponseEntity<String> ratingHotelFallback(String userId,Exception ex){
			System.out.println("Circuitbreaker executed");
			logger.info("fallback is executed {}",ex.getMessage());
			logger.info("Retry count: {}",retryCount);
			retryCount++;
			String msg="Please try after some time.Currently service is down";
			return new ResponseEntity<String>(msg,HttpStatus.BAD_REQUEST);
		}
		@GetMapping
	     public ResponseEntity<List<User>> getAllUsers(){	
			return ResponseEntity.status(HttpStatus.OK).body(userService.getAll());
		}

		public ResponseEntity<String> deleteAll() {
			//userService.deleteAll();
			return ResponseEntity.status(HttpStatus.OK).body("All users deleted successfully");
		}

		public ResponseEntity<String> deleteUserById(@PathVariable String userId) {
			//userService.delete(userId);
			return ResponseEntity.status(HttpStatus.OK).body("User deleted successfully");
		}

		public ResponseEntity<User> updateUser(@RequestBody User user) {
			return ResponseEntity.status(HttpStatus.OK).body(userService.update(user));
		}
}
