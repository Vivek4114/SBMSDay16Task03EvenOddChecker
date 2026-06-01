package com.nit.main;

import java.util.Scanner;

import com.nit.main.sbean.NumberService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SbmsDay16Task03EvenOddCheckerApplication {

    private final NumberService numberService;

    SbmsDay16Task03EvenOddCheckerApplication(NumberService numberService) {
        this.numberService = numberService;
    }

	public static void main(String[] args) {
		
		try( ConfigurableApplicationContext ctx =  SpringApplication.run(SbmsDay16Task03EvenOddCheckerApplication.class, args);
				Scanner sc =  new Scanner(System.in)){
			
			NumberService service = ctx.getBean("numberService", NumberService.class);
			System.out.println("Enter the Number For checking Even / Odd : ");
			int num = sc.nextInt();
			String check = service.evenOddCheck(num);
			System.out.println(check);
			
		}catch(Exception e ) {
			e.printStackTrace();
		}
		
		
	}

}
