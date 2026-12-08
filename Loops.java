public class Loops {
    public static void main(String[] args) {
//printing even numbers
int n = 10;

for(int i=1;i<n;i++)
{
    if(i%2==0)
    {
        System.out.println(i);
    }
}


//counting number of digits

int num =12345;
int count =0;

while(num>0)
{
    int digit = num % 10;// time complexity is o(log n)
    count++;
    num = num /10;
}
System.out.println("Count:"+count);


//product of digits

int num1 =12345;
int product =1;

while(num1>0)
{
    int digit = num1 % 10;// time complexity is o(log n)

    product = product * digit;
    
    num1 = num1 /10;
}
    System.out.println("product:"+product);

//largest

int x = 84702;
int largest =0;

while(x>0)
{
    int y = x % 10;

    if(y>largest)
    {
        largest = y;
    }
    x=x/10;

}
System.out.println("Largest:"+largest);

//reverse
int z =56598;
int rev=0;
while(z>0)
{
    int y = z % 10;

    rev = (rev*10)+ y;
    z=z/10;

}
System.out.println("reverse:"+ rev);


    }
}
