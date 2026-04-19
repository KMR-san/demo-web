package com.example.demo_web.handler;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	// RuntimeExceptionを継承した例外は以下でキャッチする
	@ExceptionHandler(IllegalAccessError.class)
	public ResponseEntity<String> handlerIllegalArgument(IllegalArgumentException e){
		// コンソールにエラー内容を出力
		System.err.println("システムエラーが発生しました:" + e.getMessage());

		// ブラウザに400 Bad Requestとメッセージを返す
		return ResponseEntity.status(400).body("Error: " + e.getMessage());
	}
}
