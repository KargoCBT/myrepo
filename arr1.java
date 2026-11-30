  
 import java.lang.*;

 class arr1
 {
  public static void main(String[] args)
  {
      int[] a = new int[]{10,11,12,13,14,15,16};


      //System.out.println("Array :"+a);

       int n=a.length;
       int sum=0;

      for(int i=0;i<n;i++)
      {
          System.out.println("a["+i+"]="+a[i]);
          sum = sum+a[i];
      }

     System.out.println("Array Sum = "+sum);
   
  }
 }