interface Myconstants
{
    float pi = 3.142f;
}

interface Mymethod extends Myconstants
{
 void areacircle(int r2);
 void arearect(int l, int b); 
}

class Myclass implements Mymethod
{
 public void areacircle(int r1)
 {
 System.out.println("area of circle " + (pi * r1 * r1));
 }
public void arearect(int l, int b)
{
 System.out.println("area of rect " + (l * b));
}
}

class myprograme
{
public static void main(String args[])
{
 Myclass m = new Myclass();
 m.areacircle(5);
 m.arearect(15,16);
}
}