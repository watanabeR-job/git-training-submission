/**
 * 
 */
package ch0.test;

/**
 * 
 */
public class obj extends mono_obj 
{
	public obj()
	{
		super();
	}
	
	public obj(Object a)
	{
		super(a.toString());
	}
	

	@Override
	public void play_A() 
	{
		_str.print_str("A");
	}

	@Override
	public void play_B() 
	{
		_str.print_str("B");
	}

	@Override
	public void play_C() 
	{
		_str.print_str("C");
	}

	
	
}
