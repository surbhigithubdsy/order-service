package com.cashinvoice.orders.entity;

import com.cashinvoice.orders.enumerator.Role;

import lombok.Data;

@Data
public class AppUser {
	private String username;
	private String password;
	private Role role;
}
