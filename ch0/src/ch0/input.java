package ch0;

import java.util.Scanner;

public class input extends system_bace
{

	//入力された文字列
	private StringBuffer text_buffer;
	
	//システムオブジェクト
	private Scanner sca;

	//get用
	public class get_text_data
	{
		
	} 
	
	public input()
	{
		super();
	}

	@Override
	public void start()
	{
		text_buffer = new StringBuffer();
		sca = new Scanner(System.in);
	}

	@Override
	public void close()
	{
		sca.close();
	}

	@Override
	public void update()
	{
		//入力取得
		text_buffer.setLength(0);
		text_buffer.append(sca.nextLine());

	}

	
	public String get_text()
	{
		return text_buffer.toString();
	}
	
	public int get_num()
	{
		return Integer.parseInt(text_buffer.toString());
	}
	
}
