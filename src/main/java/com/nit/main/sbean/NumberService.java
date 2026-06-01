package com.nit.main.sbean;

import org.springframework.stereotype.Component;

@Component("numberService")
public class NumberService {
	
	public String evenOddCheck(int num) {
		if(num % 2 == 0) 
			return "" + num + "  is  Even ";
		else 
			return "" + num + "  is  Odd ";
	}

}
