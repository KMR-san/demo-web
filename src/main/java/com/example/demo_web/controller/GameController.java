package com.example.demo_web.controller;

import com.example.demo_web.model.WheatField;
import com.example.demo_web.service.MachiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GameController {

	private final MachiService machiService;

	@Autowired // SpringがserviceのBeanをDIしてくれる
	public GameController(MachiService machiService){
		this.machiService = machiService;
	}

	@GetMapping("/dice") // ブラウザで /diceにあくせすしたときに動く
	public String rollDice(@RequestParam(name = "num") int num){
		return machiService.playTurn(num);
	}

	@GetMapping("/buy/{type}")
	public String buy(@PathVariable String type){
		machiService.buy(type);
		return type + "を購入しました！";
	}
}
