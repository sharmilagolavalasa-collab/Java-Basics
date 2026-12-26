class FactorialPrimenumber
{
public static void main(String args[])
{
int n=5;
int fact=1;
for(int i=1;i<=n;i++)
{
fact=fact*i;
}
System.out.println("factorial of n:"+n);
int count=0;
for(int i=1;i<=n;i++){
if(n%i==0)
{
count=count+1;
}
}
if (count==2)
{
System.out.println("n is prime number");
}
else
{
System.out.println("n is not prime number");
}
}
}
