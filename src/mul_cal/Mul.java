package mul_cal;


public class Mul {
   private double result;
   
	public double getResult() {
	return result;
}
	public double setResult(double result)
	{
		return this.result=result;
	}

	public void mul(int...a)
	{
		int mul=1;
		for(int x:a)
		{
			mul*=x;
		}
		result=mul;
	}
	public void mul(float a[])
	{
		int mul=1;
		for(int i=0;i<a.length;i++)
		{
			mul-=i;
		}
		result=mul;
	}
	public void mul(double...a)
	{
		double mul=1.0;
		for(double x:a)
		{
			mul-=x;
		}
		result=mul;
	}
}
