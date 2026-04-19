package com.example.demo_web.model;

public class EstablishmentFactory {
	public static Establishment create(String type) throws IllegalAccessException {
		return switch (type){
			case "wheat" -> new WheatField();
			case "cafe" -> new Cafe();
			// ほかの施設が増えたらここに追加してく
			default -> throw new IllegalAccessException("不明な施設タイプです：" + type);
		};
	}

}
