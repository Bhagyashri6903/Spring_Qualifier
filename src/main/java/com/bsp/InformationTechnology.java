package com.bsp;

import org.springframework.stereotype.Component;

@Component("Information Technology")
public class InformationTechnology implements Department {

	@Override
	public String show() {
		return "It's IT Department";
	}

}