package com.hotelapp;

import com.hotelapp.helper.Calculator;
import com.hotelapp.ui.UserInterface;

public class Main {
	public static void main(String[] args) {
		UserInterface ui = new UserInterface();
		ui.startMenu();

		Calculator.add(5, 10);
		Calculator.add(5, 10, 15);
		Calculator.add(5.5, 10.5);





	}
}