package ch0;

public abstract class enemy extends charactor
{

	public enemy()
	{
		super();
	}

	@Override
	public abstract void start();

	@Override
	public abstract void close();

	@Override
	public abstract void fram_in_text_draw(input p);

	@Override
	public abstract void update();

}
