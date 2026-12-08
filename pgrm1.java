public class pgrm1 {
    
    public static void main(String[] args) {
        

        int arr[]= {10,15,20,25,30};

        for (int i =0; i< arr.length ; i++)
        {
            for(int j= i+1; j<arr.length ; j++)

                {
                    System.out.println("("+ arr[i] + "," + arr[j] + ")");
                }

        }


    }
}
