package com.selab.iptv.model.bean;

import org.springframework.security.core.GrantedAuthority;

public enum Auth implements GrantedAuthority {

	NONE,
	ADMIN;

	@Override
	public String getAuthority() {
		
		return "ROLE_"+this.name();
	}
}
