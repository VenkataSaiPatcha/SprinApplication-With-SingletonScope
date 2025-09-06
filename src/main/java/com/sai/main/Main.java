package com.sai.main;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.sai.config.AppConfig;
import com.sai.sbeans.GreatingMessage;

public class Main 
{
	public static void main(String[] args) 
	{
		AnnotationConfigApplicationContext ctx = 
				new AnnotationConfigApplicationContext(AppConfig.class);
			
	GreatingMessage message1=ctx.getBean("great",GreatingMessage.class);
	GreatingMessage message2=ctx.getBean("great",GreatingMessage.class);
	GreatingMessage message3=ctx.getBean("great",GreatingMessage.class);
	GreatingMessage message4=ctx.getBean("great",GreatingMessage.class);
		
	System.out.println(message1.hashCode()+"--"+message2.hashCode()+"---"+message3.hashCode()+" ----"+message4.hashCode());
	System.out.println("m1==m2 : ?"+(message1==message2));
	System.out.println("m2==m3 : ?"+(message2==message3));
	System.out.println("m3==m4 : ?"+(message3==message4));
	System.out.println("m4==m1 : ?"+(message4==message1));
	
	System.out.println("-----------------------------------");
	
		LocalDate date1= ctx.getBean("lDate1",LocalDate.class);
		LocalDate date2= ctx.getBean("lDate1",LocalDate.class);
		System.out.println("date1==date2: ?"+(date1==date2));
		
		System.out.println("----------------------------------");
		
		LocalTime time1 = ctx.getBean("lTime2",LocalTime.class);
		LocalTime time2 = ctx.getBean("lTime2",LocalTime.class);
		System.out.println("time1==time2 ?:"+(time1==time2));
	
	}

}
