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

	public void buyWheatField() {
		if (coins >= 1) { // 麦畑のコストを１と仮定
			coins -= 1;
			myTown.add(new WheatField());
		}
	}

	public void buyCafe(){
		if (coins >= 2) { // カフェのコストを２と仮定
			coins -= 2;
			myTown.add(new Cafe());
		}
	}
}
