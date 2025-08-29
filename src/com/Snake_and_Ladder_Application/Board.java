package com.Snake_and_Ladder_Application;

import java.util.HashMap;

public class Board {
	int size;
	HashMap<Integer, Integer> ladders;//start end
	HashMap<Integer, Integer> snakes;// mouth tail
	public Board(int size) {
		this.size=size;
		this.ladders=new HashMap<>();
		this.snakes=new HashMap<>();
	}
	public void addSnake(int mouth, int tail) {
		this.snakes.put(mouth,tail);
	}
	
	public void addLadders(int start, int end) {
		this.snakes.put(start,end);
	}
}
