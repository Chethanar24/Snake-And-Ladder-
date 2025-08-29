package com.Snake_and_Ladder_Application;
public class MainRunner {
	public static void main(String[] args) {
		Board board = new Board(10);
		board.addLadders(3,56);
		board.addLadders(12,36);
		board.addLadders(35,72);
		board.addLadders(21,42);
		board.addSnake(99,8);
		board.addSnake(37,10);
		board.addSnake(51,30);
		board.addSnake(93,50);
		Game game=new Game(board);
		game.addPlayer(new Player("Virat Kohli"));
		game.addPlayer(new Player("MS Dhoni"));
		game.addPlayer(new Player("Hardik Pandya"));
		game.addPlayer(new Player("Rohith Sharma"));
		game.addPlayer(new Player("KL Rahul"));
		game.start();
	}
}
