class Demo {  

    public static void main(String args[]){
       
       // --------conditional statements

        int x= 10;
        int y = 20;
        int a = 12;
        int b = 13;

        if(x > y && a<= b)
            System.out.println("hello");
        else
            System.out.println("bye");


        //-------ternary operator


        int t = 4;
        int res ;

        // if(t%2==0)
        //    res = 10;
        // else
        //     res = 30;
    
       
       // instead of above code we can write code in one line using TO
         res = t%2==0?10:30;
         System.out.println(res);

         //------switch statement

         int n = 4;

            switch(n) {
                case 1:
                    System.out.println("sunday");
                    break;
                case 2:
                    System.out.println("monday");
                    break;
                case 3:
                    System.out.println("tuesday");
                    break;
                default:
                    System.out.println("enter valid number");

         }

            

    }
}