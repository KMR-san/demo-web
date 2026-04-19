package com.example.demo_web.dto;

import com.example.demo_web.model.Establishment;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.List;

@Getter
@AllArgsConstructor
public class GameState {
	private int coins;                       // 現在の所持金
	private List<Establishment> myTown;      // 自分が持っている施設リスト
	private List<Establishment> shopItems;   // ショップで購入可能な施設リスト

	// 購入時のみ、ここに結果（メッセージなど）が入る
	private BuyResult lastBuyResult;

	// ダイスを振った結果を入れる
	private int lastDiceResult;
}
