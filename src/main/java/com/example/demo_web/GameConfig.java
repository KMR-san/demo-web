package com.example.demo_web;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@ConfigurationProperties(prefix = "game")
@Getter
@Setter
public class GameConfig {
	private Map<String, Integer> prices;   // YAMLのprices下のキーと値が自動で入る
}
