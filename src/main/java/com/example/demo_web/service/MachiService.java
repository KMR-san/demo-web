package com.example.demo_web.service;

import com.example.demo_web.model.Cafe;
import com.example.demo_web.model.Establishment;
import com.example.demo_web.model.EstablishmentFactory;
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

	public void buyEstablishment(String type) throws IllegalAccessException {
		// Factoryに指定されたタイプの施設を作ってもらう
		Establishment newFacility = EstablishmentFactory.create(type);

		// コインを支払う処理を行う
		if (this.coins >= newFacility.getCost()) {  // 購入できるかチェック
			this.coins -= newFacility.getCost();
			myTown.add(newFacility);  // 施設を自分の街に加える
		} else {
			// 買えない場合は何もしない
		}
	}
}
