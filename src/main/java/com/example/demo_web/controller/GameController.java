package com.example.demo_web.controller;

import com.example.demo_web.dto.BuyRequest;
import com.example.demo_web.dto.BuyResult;
import com.example.demo_web.dto.GameState;
import com.example.demo_web.model.WheatField;
import com.example.demo_web.service.MachiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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

	@PostMapping("/buy")
	public GameState buy(@RequestBody BuyRequest request){
		String type = request.getType().toLowerCase();
		return machiService.buyEstablishment(type);
	}
}
