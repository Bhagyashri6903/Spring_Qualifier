package com.bsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Student {

	@Qualifier("computer")
	@Autowired
	private Department Dep1;

	@Qualifier("Information Technology")
	@Autowired
	private Department Dep2;

	public Department getDep1() {
		return Dep1;
	}

	public void setDep1(Department Dep1) {
		this.Dep1 = Dep1;
	}

	public Department getDep2() {
		return Dep2;
	}

	public void setDep2(Department Dep2) {
		this.Dep2 = Dep2;
	}

	@Override
	public String toString() {
		return "Student [Dep1=" + Dep1 + ", Dep2=" + Dep2 + "]";
	}


}