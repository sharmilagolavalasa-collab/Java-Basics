class Swapnumbers{
public static void main(String args[])
{
int a=10,b=20;
int temp;
System.out.println("before swapping:"+a+""+b);
temp=a;
a=b;
b=temp;
System.out.println("after swapping by using temp:"+a+""+b);
a=a+b;
b=a-b;
a=a-b;
System.out.println("after swapping by without using temp:"+a+""+b);
}
}