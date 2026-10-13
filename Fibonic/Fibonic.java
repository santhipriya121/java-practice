class Fibonic {
    public static void main(String args[])
    {
        int a=0;
        int b=14
        System.out.print(a+" "+b);
        for(int i=2;i<20;i++)
        {
            int c=a+b;
            a=b;b=c;
            System.out.println(c);
        }
    }
}