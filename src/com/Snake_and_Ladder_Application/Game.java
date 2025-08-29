package com.Snake_and_Ladder_Application;

import java.util.LinkedList;
import java.util.Queue;

public class Game {
	Queue<Player> players;
	Board board;
	Dice dice;
	public Game(Board board) {
		this.players=new LinkedList<>();
		this.dice=new Dice();
		this.board=board;
	}
	public void addPlayer(Player player) {
		this.players.add(player);
	}
	
	public void start(){
		while(true) {
			Player currentPlayer=players.poll();
			int num=dice.roll();
			if((currentPlayer.position + num)>100){
				players.offer(currentPlayer);
				continue;
				}
			if((currentPlayer.position + num)==100) {
				System.out.println("The winner is:"+currentPlayer.name);
				break;
			}
			System.out.println(currentPlayer.name+"has moved from" + " "+ " " +currentPlayer.position+"to"+" "+(currentPlayer.position +num));
			currentPlayer.position=currentPlayer.position+num;
			players.offer(currentPlayer);
			try {
			Thread.sleep(50);
			}
			catch(InterruptedException e) {
				e.printStackTrace();
			}
		
		}
	}

}
