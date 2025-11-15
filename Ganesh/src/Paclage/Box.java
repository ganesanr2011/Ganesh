package Paclage;

public class Box 
{
int length; // instance variable
int height;
int width;
int len;
int wid;
int hei;
 static int boxvolume(int length, int height, int width)// method definition
{
int vol;
vol= length*width*height; // method body
System.out.println("Volume is  "+vol);
return vol;
}
 static void printline() // method without arguments
 {
	 System.out.println("*****************");
 }
 int volume()
 {
	 return(length*height*width);
	 
 }
 void setdimension(int a,int b, int c)
 {
	 length=a; // using this pointer to indicate object values but no use 
	 height=b;// this.length=a but without this it will work
	 width=c;
	 System.out.println(length*height/width);
 }
 Box(int l, int h, int w)  // constructor
 {
	 len=l;
	 hei=h;
	 wid=w;
	 System.out.println(len+hei+wid);
	 
  }
  protected void finalize()
 {
	
	System.out.println("Garbage collection");
	 //this method called before garbage collection for a particular object 
 }
	public static void main(String[] args) 
	{
Box blackbox = new Box(5,6,7); // values initialized using constructor
Box whitebox = new Box(8,9,10);// at the time of object created
blackbox.length=10;
whitebox.length=20;
blackbox.height=30;
blackbox.width=40;
printline(); // method calling without arguments
boxvolume(5,6,7); // method passing arguments
System.out.println(boxvolume(8,5,2)); 
System.out.println(boxvolume(1,2,8));
blackbox.setdimension(28,65,87);
whitebox.setdimension(228,6,87);
System.out.println("Blackbox volume  "+blackbox.volume());
System.out.println("Whitebox volume  "+whitebox.volume());//
/* Calling method using object is calling invoking a method 
  */
printline();
blackbox.setdimension(228,65,87);
Box Greybox= new Box(22,54,74); // constructor initialization
blackbox=null; // object memory space dereference
Greybox=blackbox; // release blackbox from memory allocation
new Box(8,6,9); //anonymous object-> object created but not used. 
/*this pointer used to refer instance variable when both local and 
 * instance variable under the same name. it is used when initialize 
 * value for method variables. try to use different variable name instead
 * of instance variable name.
*/
	}

}
