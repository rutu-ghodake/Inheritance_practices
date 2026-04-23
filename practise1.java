class value
{
	int x,y;
	void setvalue(int x,int y)
	{
		this.x=x;
		this.y=y;
	}
}
class add extends value
{
	int getadd()
	{
		return x+y;
	}
}
class mul extends value
{
	int getmul()
	{
		return this.x*this.y;
	}
}
public class practics1
{
	public static void main(String x[])
	{
		add ad=new add();
		ad.setvalue(10,20);
		int result=ad.getadd();
		System.out.println("addition is "+result);
		mul m=new mul();
		m.setvalue(5,4);
		result=m.getmul();
		System.out.println("multiplication is "+result);
	}
}