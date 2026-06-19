package webElementMethods;

public class ReturnTypestudy {
    static void main(String[] args) {

          addition();
          int sum = addition1();

    }
    public static void addition()
    {
       int sum1= 10+2;
        System.out.println("addition is "+ sum1);
    }

    public static int addition1()
    {
        int sum = 20+10;
        System.out.println("addition1 is "+ sum);
        return sum;

    }
}

