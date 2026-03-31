import java.util.*;
class Task1
{
public static void main(String args[])
{
int number;
int gnumber;
outer:while(true)
{
Random r1=new Random();
number=r1.nextInt(100);
Scanner s1=new Scanner(System.in);
System.out.println("Guessing Number");
System.out.println("Maximum Points:5");
int i=1;
int p=0;
while(i<=5)
{
System.out.println("Guess The Number upto 100...");
System.out.println("Guess The Number:-");
gnumber=s1.nextInt();
if(number==gnumber)
{
System.out.println("Congratulation..!,Your Guess iS RIGHT");
System.out.println("Congrats!You Gets a 5 Points.");
p=5;
if(i==1)
{
p=5;
break;
}
break;
}
else if(number-10>gnumber)
{
System.out.println("Number is Too High!");
i++;
continue;
}
else if(number>gnumber && gnumber>number-10)
{
System.out.println("Number is very close!and Number is High");
p++;
if(i==5 && p==4)
{
p=4;
}
i++;
continue;
}
else if(number+10<gnumber)
{
System.out.println("Number is Too Low!");
i++;
continue;
}
else if(number<gnumber && gnumber<number+10)
{
System.out.println("Number is very close!and Number is Low!");
p++;
if(i==5 && p==4)
{
p=4;
}
i++;
continue;
}
}
System.out.println("Points Obtained:-"+p);
if(i<=5)
{
int x;
System.out.println("Want To Play Match Again1");
System.out.println("If Yes Then Enter 1 and If not Then Enter 2");
x=s1.nextInt();
switch(x)
{
case 1:
continue outer;
case 2:
break outer;
default:
break outer;
}
}
if(i>5)
{
int x;
System.out.println("Sorry...Rounds Are Over,You Lost The Match!");
System.out.println("Want To Play Match Again1");
System.out.println("If Yes Then Enter 1 and If not Then Enter 2");
x=s1.nextInt();
switch(x)
{
case 1:
continue outer;
case 2:
break outer;
default:
break outer;
}
}
}
}
}











