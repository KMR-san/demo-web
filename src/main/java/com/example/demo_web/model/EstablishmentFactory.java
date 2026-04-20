package com.example.demo_web.model;

import com.example.demo_web.GameConfig;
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
		return config.getEstablishments().stream()  // 全施設リストを流す
				.filter(c -> c.getId().equals(type))  // idが一致するものだけを抽出
				.findFirst()  // 最初に見つかった１つを取る
				// Config（設計図）をEstablishmentインスタンスに変換（Map）
				.map(c -> new Establishment(
						c.getId(),
						c.getName(),
						c.getCost(),
						c.getTriggerNumbers(),
						c.getReward()
				))
				.orElseThrow(() -> new RuntimeException("施設が見つかりません： " + type));
	}

	public List<Establishment> getShopItemList(){
		return config.getEstablishments().stream()
				.map(c -> create(c.getId()))
				.collect(Collectors.toList());
	}

}
