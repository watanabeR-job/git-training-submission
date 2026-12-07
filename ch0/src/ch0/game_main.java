package ch0;

public class game_main extends system_bace
{
	// ゲームオブジェクト

	// システムオブジェクト
	private input input;

	public game_main()
	{
		super();
	}

	@Override
	public void start()
	{
		// 生成
		input = new input();
		input.start();

	}

	@Override
	public void close()
	{
		input.close();

	}

	@Override
	public void update()
	{
		//コマンド選択画面
		
		
		//入力を取得
		input.update();
		
		//キャラ更新
		
		
		//勝敗判定
		destroy();
		
	}

	
	
	//ゲームループ
	void run()
	{
	
		while(this.is_destroy() == false)
		{
			update();
		}
		
		print_str_len("ゲーム終了");
		
	}
	
	
	
	public input get_input()
	{
		return input;
	}
	
}
