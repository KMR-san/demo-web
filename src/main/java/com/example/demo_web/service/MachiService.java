package com.example.demo_web.service;

import com.example.demo_web.dto.BuyResult;
import com.example.demo_web.dto.GameState;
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
//		myTown.add(new WheatField());
	}

	public String playTurn(int rolledNumber){
		int earned = 0;
		for (Establishment establishment : myTown){
			earned += establishment.activate(rolledNumber);
		}
		coins += earned;
		return "サイコロ：" + rolledNumber + " | 獲得: " + earned + " | 総所持金: " + coins;
	}

	public GameState buyEstablishment(String type) {
		try {
			// Factoryに指定されたタイプの施設を作ってもらう
			Establishment newFacility = EstablishmentFactory.create(type);

			// コインを支払う処理を行う
			if (this.coins >= newFacility.getCost()) {  // 購入できるかチェック
				this.coins -= newFacility.getCost();
				myTown.add(newFacility);  // 施設を自分の街に加える
				BuyResult result = new BuyResult(true, "購入成功！", this.coins);
				List<Establishment> shopItems = EstablishmentFactory.getShopItemList(); // 購入できる施設リスト
				return new GameState(this.coins, this.myTown, shopItems, result);
			} else {
				// 買えない場合は何もしない
				BuyResult result = new BuyResult(false, "お金が足りません", this.coins);
				List<Establishment> shopItems = EstablishmentFactory.getShopItemList(); // 購入できる施設リスト
				return new GameState(this.coins, this.myTown, shopItems, result);
			}
		} catch (IllegalAccessException e){
			BuyResult result = new BuyResult(false, "購入エラー：" + e.getMessage(), this.coins);
			List<Establishment> shopItems = EstablishmentFactory.getShopItemList(); // 購入できる施設リスト
			return new GameState(this.coins, this.myTown, shopItems, result);
		}

		
	}
}
