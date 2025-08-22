package Com.spring_04_Projects._03_Spri_byType_pro;

import org.springframework.context.support.ClassPathXmlApplicationContext;


public class App 
{
    public static void main( String[] args )
    {
    	// Instructing spring framwork to start its activity
    	ClassPathXmlApplicationContext ctx=new ClassPathXmlApplicationContext("ByType.xml");
    	
    	Engine engobj1=(Engine)ctx.getBean("eng1");
        System.out.println( engobj1 );
        
        Employee empobj=(Employee)ctx.getBean("emp");
        System.out.println( empobj );
                       
        Car carobj=(Car)ctx.getBean("cr");
        System.out.println( carobj);
    }
}
