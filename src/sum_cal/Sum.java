package sum_cal;

public class Sum {
   private double result;
   
	public double getResult() {
	return result;
}
	public double setResult(double result)
	{
		return this.result=result;
	}

	public void sum(int...a)
	{
		int sum=0;
		for(int x:a)
		{
			sum+=x;
		}
		result=sum;
	}
	public void sum(float a[])
	{
		int sum=0;
		for(int i=0;i<a.length;i++)
		{
			sum+=i;
		}
		result=sum;
	}
	public void sum(double...a)
	{
		int sum=0;
		for(double x:a)
		{
			sum+=x;
		}
		result=sum;
	}
}

