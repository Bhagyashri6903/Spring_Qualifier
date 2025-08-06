package com.bsp;

import org.springframework.stereotype.Component;

@Component("computer")
public class Computer implements Department {

	@Override
	public String show() {	
		return "It's Computer Department";
	}

}