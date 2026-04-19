package com.example.demo_web.model;

import org.apache.catalina.LifecycleState;

import java.util.List;

public class EstablishmentFactory {

	static final int WHEATFIELD_COST = 1;
	static final int CAFE_COST = 2;

	public static Establishment create(String type) throws IllegalAccessException {
		return switch (type){
			case "wheat" -> new WheatField(WHEATFIELD_COST);
			case "cafe" -> new Cafe(CAFE_COST);
			// ほかの施設が増えたらここに追加してく
			default -> throw new IllegalAccessException("不明な施設タイプです：" + type);
		};
	}

	public static List<Establishment> getShopItemList(){
		return List.of(
				new WheatField(WHEATFIELD_COST),
				new Cafe(CAFE_COST)
				// 今後ここを増やすだけで、ショップと購入ロジックの両方が更新される
		);
	}

}
