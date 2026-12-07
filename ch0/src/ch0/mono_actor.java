package ch0;

public abstract class mono_actor 
{
	//破棄フラグ
	private boolean is_destroy;

	protected mono_actor() 
	{
		is_destroy = false;
	}
	
	//初期化
	public abstract void start();
	
	//終了
	public abstract void close();
	
	//更新処理
	public abstract void update();

	//破棄フラグon
	public void destroy()
	{
		is_destroy = true;
	}
	
	//フラグ確認
	public boolean is_destroy()
	{
		return is_destroy;
	}
	
	
	//入力補助
	public static void print_str(String str, Object... obj)
	{
		System.out.printf(str, obj);
	}
	
	//１行入力
	public static void print_str_len(String str, Object... obj)
	{
		System.out.printf(str, obj);
		System.out.printf("\n");
	}
	
}
