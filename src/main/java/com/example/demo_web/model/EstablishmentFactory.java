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
		// 設定ファイルから価格を取得。なければデフォルト値を設定
		int cost = config.getPrices().getOrDefault(type, 0);

		return switch (type){
			case "wheat" -> new WheatField(cost);
			case "cafe" -> new Cafe(cost);
			// ほかの施設が増えたらここに追加してく
			default -> throw new IllegalAccessException("不明な施設タイプです：" + type);
		};
	}

	public List<Establishment> getShopItemList(){
		return List.of(
				new WheatField(config.getPrices().get("wheat")),
				new Cafe(config.getPrices().get("cafe"))
				// 今後ここを増やすだけで、ショップと購入ロジックの両方が更新される
		);
	}

}
