package autowiring;

import org.springframework.context.support.ClassPathXmlApplicationContext;



public class Controller {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ClassPathXmlApplicationContext con=new ClassPathXmlApplicationContext("applicationContext.xml");
		System.out.println("Autowiring");
		Employee emp =(Employee) con.getBean("empbean");
		System.out.println(emp.toString());
		con.close();
		

	}
}
