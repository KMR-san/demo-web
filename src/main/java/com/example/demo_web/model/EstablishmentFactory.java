package com.example.demo_web.model;

import com.example.demo_web.GameConfig;
import org.apache.catalina.LifecycleState;
import org.springframework.stereotype.Component;

import java.util.List;
@Component // Bean化
public class EstablishmentFactory {
	private final GameConfig config;

	// コンストラクタでGameConfigを受け取る（Springが自動で渡してくれる）
	public EstablishmentFactory(GameConfig config){
		this.config = config;
	}

	public Establishment create(String type) throws IllegalAccessException {
		// Configファイルから指定されたタイプの施設情報を取得
		GameConfig.EstablishmentConfig detail = config.getPrices().get(type);

		if (detail == null){
			throw new IllegalAccessException("未定義の施設タイプです：" + type);
		}

		return new Establishment(
				detail.getName(),
				detail.getCost(),
				detail.getTrigger(),
				detail.getReward()
		);
	}

//	public List<Establishment> getShopItemList(){
//		return List.of(
//				new WheatField(config.getPrices().get("wheat")),
//				new Cafe(config.getPrices().get("cafe"))
//				// 今後ここを増やすだけで、ショップと購入ロジックの両方が更新される
//		);
//	}

}
