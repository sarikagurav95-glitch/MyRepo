package customException;

public class SeniorCitizenQualify {
    static void main(String[] args) {
        int age =60;
        if( age >= 60 )
        {
            throw new SeniorCitizenException(" you are not eligible above age 60 for work");
        }else {
            System.out.println("yor are eligible");
        }
    }
}
