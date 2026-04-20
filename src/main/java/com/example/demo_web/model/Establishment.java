package com.example.demo_web.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class Establishment {
	private String id;
	private String name;
	private int cost;
	private List<Integer> triggerNumbers;
	private int reward;

	public int getEarnings(int diceRoll){
		return (this.triggerNumbers.contains(diceRoll)) ? this.reward : 0;
	}
}
