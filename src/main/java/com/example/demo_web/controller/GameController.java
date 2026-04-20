package com.example.demo_web.controller;

import com.example.demo_web.dto.BuyRequest;
import com.example.demo_web.dto.GameState;
import com.example.demo_web.service.MachiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")  // すべてのメソッドの先頭に/apiがつく
public class GameController {

	private final MachiService machiService;

	@Autowired // SpringがserviceのBeanをDIしてくれる
	public GameController(MachiService machiService){
		this.machiService = machiService;
	}

	@GetMapping("/game")
	public GameState getGameState(){
		return machiService.getGameState(null);
	}

	@PostMapping("/buy")
	public GameState buy(@RequestBody BuyRequest request){
		String type = request.getType().toLowerCase();
		return machiService.buyEstablishment(type);
	}

	@PostMapping("/roll")
	public GameState roll(){
		return machiService.rollDice();
	}
}
