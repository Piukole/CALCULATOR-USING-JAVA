package calculation;
import sum_cal.Sum;
import sub_cal.Sub;
import mul_cal.Mul;
import div_cal.Div;
import java.util.Scanner;
public class Calculator {
  public static void main(String args[])
  {
	 Sum ob1=new Sum();
	 Sub ob2=new Sub();
	 Mul ob3=new Mul();
	 Div ob4=new Div();
	 int arr[]= {6,7,8};
	 ob1.sum(10,20,30,40,50);
	 System.out.println("sum = "+ob1.getResult());
	 ob1.sum(10.0,20.0,30.0);
	 System.out.println("sum = "+ob1.getResult());
	 ob1.sum(arr);
	 System.out.println("sum = "+ob1.getResult());
	 ob2.sub(10,20,30,40,50);
	 System.out.println("sub = "+ob2.getResult());
	 ob2.sub(10.0,20.0,30.0);
	 System.out.println("sub = "+ob2.getResult());
	 ob2.sub(arr);
	 System.out.println("sub = "+ob2.getResult());
	 ob3.mul(10,20,30,40,50);
	 System.out.println("mul = "+ob3.getResult());
	 ob3.mul(10.0,20.0,30.0);
	 System.out.println("mul = "+ob3.getResult());
	 ob3.mul(arr);
	 System.out.println("Mul = "+ob3.getResult());
	 ob4.div(20, 10);
	 ob1.sum(arr);
	 System.out.println("sum = "+ob1.getResult());
	 
	 
  }
}
