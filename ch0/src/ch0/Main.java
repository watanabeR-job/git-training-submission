package ch0;

public class Main 
{

	public static void main(String[] args) 
	{
		System.out.println("Hello, Stone World!");
		
		//ゲームシステム
		game_main game = new game_main();
		
		game.start();
		game.run();
		game.close();
		
		return;		
		
	}

}
