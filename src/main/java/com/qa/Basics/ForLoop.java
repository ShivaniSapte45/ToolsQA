package com.qa.Basics;

public class ForLoop {
	
	public void splitNameTest(String name, String textPass)
	{
		String[] splitedName = name.split(":");
		for(String sName : splitedName)
		{
			if(sName.contains(textPass)) {
				System.out.println(sName);
			}
			
		}
	}
	
	public void hashMapTest()
	{
		
	}
}
