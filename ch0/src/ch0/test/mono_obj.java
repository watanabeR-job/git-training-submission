/**
 * 
 */
package ch0.test;


/**
 * 
 */
public abstract class mono_obj implements A, B, C 
{
	protected mono_obj()
	{
		_str.print_str("mono default コンストラクタ起動");	
	}
	
	protected mono_obj(String str)
	{
		_str.print_str("mono 引数(%s) コンストラクタ起動", str);	
	}
	
	public Runnable[] get_play() 
	{
		Runnable[] arr = new Runnable[3];
		arr[0] = () -> { this.play_A(); };
		arr[1] = () -> { this.play_B(); };
		arr[2] = () -> { this.play_C(); };
		return arr;
	}

}
