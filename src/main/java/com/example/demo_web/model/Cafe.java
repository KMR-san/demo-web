package com.example.demo_web.model;

public class Cafe extends Establishment{
	public Cafe(int cost){
		super("カフェ", 3, cost);
	}

	@Override
	public int activate(int rolledNumber){
		// サイコロの目が３なら２を返す、それ以外なら０を返す
		if (rolledNumber == this.getTriggerNumber()){
			return 2;
		}
		return 0;
	}
}
