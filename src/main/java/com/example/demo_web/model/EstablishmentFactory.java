package com.example.demo_web.model;

import com.example.demo_web.GameConfig;
import org.apache.catalina.LifecycleState;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component // Bean化
public class EstablishmentFactory {
	private final GameConfig config;

	// コンストラクタでGameConfigを受け取る（Springが自動で渡してくれる）
	public EstablishmentFactory(GameConfig config){
		this.config = config;
	}

	public Establishment create(String type) {
		// Configファイルから指定されたタイプの施設情報を取得
		GameConfig.EstablishmentConfig detail = config.getPrices().get(type);

		if (detail == null){
			throw new IllegalArgumentException("未定義の施設タイプです：" + type);
		}

		return new Establishment(
				detail.getName(),
				detail.getCost(),
				detail.getTrigger(),
				detail.getReward()
		);
	}

	public List<Establishment> getShopItemList(){
		return config.getPrices().keySet().stream()  // Pricesのキーだけの集合をstream(ベルトコンベア）に乗せる
				.map(this::create)  // 各キーに対してcreate(type)を実行してEstablishmentオブジェクトに変換
				.collect(Collectors.toList());  // Establishmentオブジェクトを再びリストとして箱詰めする
	}

}
