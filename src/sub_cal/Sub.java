package sub_cal;


public class Sub {
   private double result;
   
	public double getResult() {
	return result;
}
	public double setResult(double result)
	{
		return this.result=result;
	}

	public void sub(int...a)
	{
		int sub=0;
		for(int x:a)
		{
			sub-=x;
		}
		result=sub;
	}
	public void sub(float a[])
	{
		int sub=0;
		for(int i=0;i<a.length;i++)
		{
			sub-=i;
		}
		result=sub;
	}
	public void sub(double...a)
	{
		double sub=0;
		for(double x:a)
		{
			sub-=x;
		}
		result=sub;
	}
}


