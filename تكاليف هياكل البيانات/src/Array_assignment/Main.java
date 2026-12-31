package Array_assignment;

public class Main {
     public static void main(String[] args) {
     //Q2
        Array arr=new Array();

        int []a={10,20,30,40,50};

        a=arr.removeRandom(a);
        arr.traversal(a);

        System.out.println("---------------------------");


       //Q4
        int []n={1,2,3,4,5};

        arr.reverse(n);
        arr.traversal(n);

    }

}
