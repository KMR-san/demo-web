package com.example.demo_web.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Establishment {
	private String name;
	private int trigger;
	private int cost;
	private int reward;

	public int getEarnings(int diceRoll){
		return (this.trigger == diceRoll) ? this.reward : 0;
	}
}
