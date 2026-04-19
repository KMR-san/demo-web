package com.example.demo_web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class BuyResult {
	private final boolean success;  // 成功か失敗か
	private final String message;   // 画面に表示するメッセージ
	private final int currentCoins;  // 更新後の所持金
}
