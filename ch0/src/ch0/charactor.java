package ch0;

public abstract class charactor extends mono_actor
{

	public final static class param
	{
		public int hp    = 0;
		public int mp    = 0;
		public int atk   = 0;
		public int def   = 0;
		public int speed = 0;

		public param()
		{

		}

		public param(int h, int m, int a, int d, int s)
		{
			hp = h;
			mp = m;
			atk = a;
			def = d;
			speed = s;
		}
	}

	public enum parameter
	{
		hp
		{
			@Override
			public int get(param p)
			{
				return p.hp;
			}

			@Override
			public void set(param p, int n)
			{
				p.hp = n;
			}
		},
		mp
		{
			@Override
			public int get(param p)
			{
				return p.mp;
			}

			@Override
			public void set(param p, int n)
			{
				p.mp = n;
			}
		},
		atk
		{
			@Override
			public int get(param p)
			{
				return p.atk;
			}

			@Override
			public void set(param p, int n)
			{
				p.atk = n;
			}
		},
		def
		{
			@Override
			public int get(param p)
			{
				return p.def;
			}

			@Override
			public void set(param p, int n)
			{
				p.def = n;
			}
		},
		speed
		{
			@Override
			public int get(param p)
			{
				return p.speed;
			}

			@Override
			public void set(param p, int n)
			{
				p.speed = n;
			}
		};

		public abstract int get(param p);

		public abstract void set(param p, int n);
	}

	// ステータス
	private param param;

	public charactor()
	{
		super();
		param = new param();
	}

	@Override
	public abstract void start();

	@Override
	public abstract void close();

	// フレーム開始時のテキスト
	public abstract void fram_in_text_draw(input p);

	@Override
	public abstract void update();

	public int get_param(parameter p)
	{
		return p.get(param);
	}

	protected void set_param(parameter p, int n)
	{
		p.set(param, n);
	}

	protected void set_param(param n)
	{
		param = n;
	}

}
