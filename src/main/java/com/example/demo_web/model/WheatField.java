package com.example.demo_web.model;

public class WheatField extends Establishment{
	public WheatField(){
		super("麦畑", 1, 1);
	}

	@Override
	public int activate(int rolledNumber){
		// サイコロの目が１なら１コイン獲得、そうでなければ０
		if (rolledNumber == this.getTriggerNumber()){
			return 1;
		}
		return 0;
	}
}
