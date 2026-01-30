class Student
{
    int rollno=4;
    void display()
    {
        System.out.println("parent method");
    }
}
class Kid extends Student
{
int rollno=67;
public void show()
{
    sytem.out.println("child method")
}
}
public class inherit2
{
    public static void main(String[])args
    {
        Kid k1=new Kid2();
        system.out.println(k1.rollno);
        k1.show();
    }
}