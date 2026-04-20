package com.example.demo_web;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Component
@ConfigurationProperties(prefix = "game")  // application.ymlのgameより下を取得
@Getter @Setter
public class GameConfig {
	private List<EstablishmentConfig> establishments;   // YAMLのestablishmentsリストを取得

	@Getter @Setter
	public static class EstablishmentConfig {
		private String id;
		private String name;
		private int cost;
		private List<Integer> triggerNumbers;
		private int reward;
	}
}
