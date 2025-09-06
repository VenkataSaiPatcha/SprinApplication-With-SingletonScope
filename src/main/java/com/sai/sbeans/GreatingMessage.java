package com.sai.sbeans;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("great")
@Scope("singleton")
public class GreatingMessage 
{
	@Autowired
	@Qualifier("lDate1")
	private LocalDate lDate;
	@Autowired
	private LocalTime lTime;
	
	public GreatingMessage() 
	{
		System.out.println("GreatingMessage.GreatingMessage():: 0 - param");
	}
	
	public String getGreatMessage(String user)
	{
		int day = lDate.getDayOfMonth();
		int hour = lTime.now().getHour();
		if(day==0 || hour==0)
			return null;
		return user+" Today is ::"+day+" and current hour is ::"+hour;
	}
}
