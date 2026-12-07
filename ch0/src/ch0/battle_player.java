package ch0;

import java.util.Random;

public class battle_player extends system_bace
{
	//設定用
	public final static class info
	{
		public int player;
		public int enemy;
		public charactor.param player_palam_range;
		public charactor.param enemy_palam_range;
		long rand_seed;
		
		public info()
		{
			player = 1;
			enemy = 1;
			player_palam_range = new charactor.param(100,100,100,100,100);
			enemy_palam_range = new charactor.param(100,100,100,100,100);
			create_seed();
		}
		
		public void create_seed()
		{
			rand_seed = System.nanoTime();
		}
	}
	

	//乱数
	Random rand;
	
	public battle_player()
	{
		super();
		rand = new Random();
	}

	@Override
	public void start()
	{
		info f = new info();
		f.create_seed();
		this.start(f);
	}
	
	public void start(info info)
	{
		
	}
	

	@Override
	public void close()
	{
		

	}

	@Override
	public void update()
	{
		

	}

}
