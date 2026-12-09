using System;
class user{
   
     static void Main()
	 {
		 Console.WriteLine("enter your name:");
		 string name=Console.ReadLine();
         Console.WriteLine("your name is="+name);
         Console.WriteLine("enter your age=");
         int age=Convert.ToInt32(Console.ReadLine());	
         Console.WriteLine("your age is="+age);
         
         long rollno=Convert.ToInt64(Console.ReadLine());	
         Console.WriteLine("your rollno is="+rollno);
		 
         Console.WriteLine("enter your adhar number");
		 
		 double adhar=Convert.ToDouble(Console.ReadLine());	
         Console.WriteLine("your adhar number="+adhar);
		 
	 }	
}	 