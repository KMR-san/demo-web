package com.example.demo_web.service;

import com.example.demo_web.model.Cafe;
import com.example.demo_web.model.Establishment;
import com.example.demo_web.model.WheatField;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service // springがBeanを作成してくれる
public class MachiService {
	private int coins = 3; // 初期所持金
	private List<Establishment> myTown = new ArrayList<>();

	public MachiService(){
		// 最初から麦畑を１つ持っていることにする
		myTown.add(new WheatField());
	}

	public String playTurn(int rolledNumber){
		int earned = 0;
		for (Establishment establishment : myTown){
			earned += establishment.activate(rolledNumber);
		}
		coins += earned;
		return "サイコロ：" + rolledNumber + " | 獲得: " + earned + " | 総所持金: " + coins;
	}

	public String buy(String type){
		if (type.equals("wheat") && coins >= 1){
			coins -= 1;
			myTown.add(new WheatField());
			return type + "を購入しました！";
		} else if (type.equals("cafe") && coins >= 2) {
			coins -= 2;
			myTown.add(new Cafe());
			return type + "を購入しました！";
		}
		return type + " という施設はありません";
	}
}
