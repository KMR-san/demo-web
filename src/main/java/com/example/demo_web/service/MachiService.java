package com.example.demo_web.service;

import com.example.demo_web.dto.BuyResult;
import com.example.demo_web.dto.GameState;
import com.example.demo_web.model.Establishment;
import com.example.demo_web.model.EstablishmentFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service // springがBeanを作成してくれる
public class MachiService {

	private final EstablishmentFactory factory;

	private int coins = 3; // 初期所持金
	private List<Establishment> myTown = new ArrayList<>();
	private int lastDiceResult;

	public MachiService(EstablishmentFactory factory){
		this.factory = factory;
	}

	public String playTurn(int rolledNumber){
		int earned = 0;
		for (Establishment establishment : myTown){
			earned += establishment.activate(rolledNumber);
		}
		coins += earned;
		return "サイコロ：" + rolledNumber + " | 獲得: " + earned + " | 総所持金: " + coins;
	}

	public GameState rollDice(){
		// ダイスを振る（１～６のランダム）
		int diceRoll = new java.util.Random().nextInt(6) + 1;
		this.lastDiceResult = diceRoll;
		// 所持金がどれだけ増えるかを計算する
		for (Establishment facility: myTown){
			if (facility.getTriggerNumber() == this.lastDiceResult) {
				this.coins += 1; // いったん１コイン獲得
			}
		}
		return getGameState(null);
	}

	public GameState buyEstablishment(String type) {
		try {
			// Factoryに指定されたタイプの施設を作ってもらう
			Establishment newFacility = factory.create(type);

			// コインを支払う処理を行う
			if (this.coins >= newFacility.getCost()) {  // 購入できるかチェック
				this.coins -= newFacility.getCost();
				myTown.add(newFacility);  // 施設を自分の街に加える
				BuyResult result = new BuyResult(true, "購入成功！", this.coins);
				return getGameState(result);
			} else {
				// 買えない場合は何もしない
				BuyResult result = new BuyResult(false, "お金が足りません", this.coins);
				return getGameState(result);
			}
		} catch (Exception e){
			BuyResult result = new BuyResult(false, "購入エラー：" + e.getMessage(), this.coins);
			return getGameState(result);
		}
	}

	public GameState getGameState(BuyResult result){
		List<Establishment> shopItems = factory.getShopItemList();
		return new GameState(this.coins, this.myTown, shopItems, result, this.lastDiceResult);
	}
}
