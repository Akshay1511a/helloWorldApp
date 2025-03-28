package com.user.entity;

import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name="micro_users")
@NoArgsConstructor
@Data
@ToString
@AllArgsConstructor
public class User {
	@Id
	@Column(name="User_Id")
	private String userId;
	private String about;
	private String email;
	private String name;
	@Transient
	private List<Rating> ratings =new ArrayList<>();
	//okta settings
	//Domain-dev-bu65rd7pf2ptl8rk.us.auth0.com
	//Client-Id: e5xAWJ9UJGeyVOY3oQyKBEHaSFsCGtLs
	//Client secret: A12pXhugO2eG9Lh_I3hgD-8iaH4vvbntbKLt-JfGfa7CsI_9cGZsSVWF8kD52-un
	
}
