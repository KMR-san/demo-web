package com.example.demo_web.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public abstract class Establishment {
	protected String name;
	protected int triggerNumber;

	public abstract int activate(int rolledNumber);
}
