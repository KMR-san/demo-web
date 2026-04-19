package com.example.demo_web.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public abstract class Establishment {
	private String name;
	private int triggerNumber;
	private int cost;

	public abstract int activate(int rolledNumber);
}
