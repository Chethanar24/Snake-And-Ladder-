package com.Snake_and_Ladder_Application;

public class Dice {
public int roll() {
	int num=(int)(Math.random()*10);
	num=num%6;
	num=num+1;
	return num;
}
}
