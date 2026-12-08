public class Pgrm5 {



    public static void main (String [] args)
    {
        //reverse of an array
        int arr[]= {10,20,30,40,50};

        for(int i =arr.length-1; i>=0 ; i--)
        {
            System.out.println(arr[i]);
        }


        //average of array elements

        int sum =0;
        for (int i=0; i <arr.length ; i++)
        {
            sum = sum + arr[i];
        }

        System.out.println("Average:"+ (sum/arr.length));

        //how many elements are greater than a given number

        int target = 20;
        int count =0;

        for(int i =0 ; i<arr.length ; i++)
        {
            if(arr[i]>target)
            {
                count++;
            }
            continue;
        }
        System.out.println("count:"+count);

        //smallest

        int smallest =arr[0];

        for(int i =0 ; i< arr . length ; i++)
        {
            if(arr[i]<smallest){
                smallest = arr[i];
            }
        }
        System.out.println("smallest:"+smallest);

        //check whether all elements are positive

        for(int i=0;i<arr.length ;i++)
        {
            if(arr[i]>0)
            {
                System.out.println("positive");
            }
        }
    }
}
