package Array_assignment;

public class Array {
     //Q2
    public int[] removeRandom(int []a){
        if(a.length==0)
            return a;

        int index=(int)(Math.random()*a.length);
        System.out.println("Deleted element: "+a[index]);

        int []b=new int[a.length-1];

        for(int i=0,j=0;i<a.length;i++){
            if(i!=index){
                b[j]=a[i];
                j++;
            }
        }
        return b;
    }

    //Q4
    public void reverse(int []a){
        int temp;

        for(int i=0;i<a.length/2;i++){
            temp=a[i];
            a[i]=a[a.length-1-i];
            a[a.length-1-i]=temp;
        }
    }

    public void traversal(int[]n){
      for(int i=0;i<n.length;i++)
          System.out.println(n[i]+" ");
    }

}
