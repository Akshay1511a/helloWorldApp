package com.user.service;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.user.entity.Hotel;
import com.user.entity.Rating;
import com.user.entity.User;
import com.user.exception.ResourceNotFound;
import com.user.external.services.HotelService;
import com.user.repository.UserRepo;

@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepo userRepo;
	@Autowired
	private RestTemplate restTemplate;
	@Autowired
	private HotelService hotelService;

	private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

	@Override
	public User create(User hotel) {
		if (hotel != null) {
			String randomId = UUID.randomUUID().toString();
			hotel.setUserId(randomId);

			return userRepo.save(hotel);
		} else
			return null;
	}

	@Override
	public List<User> getAll() {
		List<User> users = userRepo.findAll();
		if (users.isEmpty()) {
			return Collections.emptyList();
		}
		return users;
	}

	@Override
	public User get(String id) {

		User user = userRepo.findById(id).orElseThrow(() -> new ResourceNotFound("User not found for given id: " + id));

		Rating[] forObject = restTemplate.getForObject("http://RATINGSERVICE/ratings/users/" + user.getUserId(),
				Rating[].class);
		extracted(forObject);

		List<Rating> ratingList = Arrays.stream(forObject).map(rating -> {

			// ResponseEntity<Hotel> forEntity =
			// restTemplate.getForEntity("http://HOTELSERVICE/hotels/"+rating.getHotelId(),
			// Hotel.class);
			// Hotel hotel = forEntity.getBody();
			Hotel hotel = hotelService.getHotel(rating.getHotelId());
			logger.info("response statuse code:{}", hotel);
			rating.setHotel(hotel);
			return rating;
		}).collect(Collectors.toList());

		user.setRatings(ratingList);
		logger.info("user:{}", user);
		return user;
	}

	private void extracted(Rating[] forObject) {
		for (Object rating : forObject) {
			logger.info("rating:{}", rating);
		}
	}

	
	@Override
	public User update(User user) {
		// TODO Auto-generated method stub
		return userRepo.save(user);
	}

}
