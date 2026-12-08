public class Pgrm4 {
    
    public static void main(String[] args) {

        //sum of two numbers
        int a =10;
        int b = 15;
        System.out.println("sum:"+ (a+b));

        //positive or negative

        int c= 20;

        if(c>0)
        {
            System.out.println("positive");
        }
        else{
            System.out.println("Negative");
        }

        //print numbers from 1 to n
        int n =5;
        for (int i = 1; i <= n; i++) {
            System.out.println(i);
        }
    
        //sum of numbers

        int sum =0;
        for(int i=0; i<n ;i++)
        {
            sum=sum+i;
        }
        
        
    }
}
