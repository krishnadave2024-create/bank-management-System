import java.util.*;
class Account
{
	int aNo; 
	String aName; 
	double aBalance=1000; 
	static String bName="SBI"; 
	Scanner sc=new Scanner (System.in); 
	void set() 
	{ 
		System.out.print("Enter account number :- ");
		int n=sc.nextInt(); 
		System.out.print("Enter account Holder name :- "); 
		sc.nextLine(); 
		String name=sc.nextLine(); 
		aNo=n; 
		aName=name; 
	} 
	void get() 
	{ 
		System.out.println("Account number:-"+aNo); 
		System.out.println("Account holder name:"+aName); 
		System.out.println("Account Balance:-"+aBalance); 
		System.out.println("Bank Name:" +bName); 
		System.out.println(); 
	} 
	void details(Account[] a) 
	{ 
		System.out.print("Enter account number to search: ");
		int sNo=sc.nextInt(); 
		boolean check = false; 
		for (int i=0;i<a.length;i++) 
		{
			if (sNo==a[i].aNo) 
			{
				a[i].get(); 
				check=true;
			}
		}
		if (check==false)
		{
			System.out.println("Account not found");
		}
	}
	
	void deposit(Account []a)
	{
		System.out.println("Enter account number to deposit money to:- ");
		int sNo=sc.nextInt();
		System.out.println("Enter amount:- ");
		double amt=sc.nextDouble();
		boolean check=false;
		for(int i=0;i<a.length;i++)
		{
			if(sNo==a[i].aNo)
			{
				a[i].aBalance=a[i].aBalance+amt;
				System.out.println("Money deposited successfully. ");
				System.out.println("Updated account balance:- "+a[i].aBalance);
				check=true;
			}
		}
			if(check==false)
		{
			System.out.println("Account not found");
		}
	}
	void withdraw(Account []a)
	{
		System.out.println("Enter account number to withdraw money from:- ");
		int sNo=sc.nextInt();
		System.out.println("Enter amount:- ");
		double amt=sc.nextDouble();
		boolean check=false;
		for(int i=0;i<a.length;i++)
		{
			if(sNo==a[i].aNo)
			{
				if(amt<=a[i].aBalance)
				{
					a[i].aBalance=a[i].aBalance-amt;
					System.out.println("Money withdrawn successfully. ");
					System.out.println("Updated account balance:- "+a[i].aBalance);
					check=true;
				}
				else
				{
					System.out.println("Not sufficient balance");
				}
			}
		}
			if(check==false)
		{
			System.out.println("Account not found");
		}
	}
	void bal(Account []a)
	{
		System.out.println("Enter balance to search:- ");
		double bal1=sc.nextDouble();
		boolean check=false;
		for(int i=0;i<a.length;i++)
		{
			if (a[i].aBalance==bal1)
			{
				a[i].get();
				check=true;
			}
		}
		if(check==false)
		{
			System.out.println("Account with "+bal1+" amount not found. ");
		}
	}
}
class Main
{
	static Scanner sc=new Scanner(System.in);
	public static void main(String args[])
	{
		Account obj=new Account();
		System.out.println("Enter number of Accounts:- ");
		int no=sc.nextInt();
		Account[] a=new Account[no];
		for(int i=0;i<a.length;i++)
		{
			System.out.println("Enter details of Account-"+(i+1)+":-");
			a[i]=new Account();
			a[i].set();
		}
		boolean g=true;
		while(g)
		{
			System.out.println("_____________________________________________");
			System.out.println("choice 1 to search by account number");
			System.out.println("choice 2 to deposite money ");
			System.out.println("choice 3 to withdraw money");
			System.out.println("choice 4 to find account by balance ");
			System.out.println("choice 5 to exit ");
			System.out.println("Enter choice:- ");
			int choice=sc.nextInt();
			switch(choice)
			{
				case 1:obj.details(a);
				break;
				
				case 2:obj.deposit(a);
				break;
				case 3:obj.withdraw(a);
				break;
				case 4:obj.bal(a);
				break;
				case 5:System.out.println("Exiting....");
				g=false;
				
				break;
				default:System.out.println("Enter choice between 1 to 5 only ");
			}
		}
	}
}
