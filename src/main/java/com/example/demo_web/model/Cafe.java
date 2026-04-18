package com.example.demo_web.model;

public class Cafe extends Establishment{
	public Cafe(){
		super("カフェ", 3);
	}

	@Override
	public int activate(int rolledNumber){
		// サイコロの目が３なら２を返す、それ以外なら０を返す
		if (rolledNumber == this.triggerNumber){
			return 2;
		}
		return 0;
	}
}
