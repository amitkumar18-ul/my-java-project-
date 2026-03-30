class Student
{
    int n, i;
    int fact;
    float sum = 1.0f;

    Student(int x)
    {
        n = x;
    }

  int  factorial(int x)
    {
        fact = 1;
        for (i = 1; i <= x; i++)
        {
            fact = fact * i;
        }
        return fact;
    }

    public static void main(String args[])
    {
        Student m = new Student(5);

        for (int i = 1; i <= m.n; i++)
        {
            m.sum = m.sum +( 1.0f/ (float)(m.factorial(i)));
        }

        System.out.println("Sum = " + m.sum);
    }
}