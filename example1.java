

   import java.lang.*;

  class Room
 {
     boolean flag=false;

     public void Display()
    {
       if(flag==true)
	System.out.println("Light is On it's Status "+flag);
       else if(flag==false)
	System.out.println("Light is Off it's Status "+flag);
    }
 }

 class example1
{
  public static void main(String[] args)
  {
	Room p1,p2,p3;

	p1 = new Room();
	p1.flag=true;
	p1.Display();
	p2 = new Room();
	p2.flag=false;
	p2.Display();
	p3=new Room();
	p3.flag=true;
	p3.Display();
	
	
  }
}