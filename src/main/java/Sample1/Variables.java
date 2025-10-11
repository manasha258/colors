package Sample1;

import java.sql.SQLOutput;

public class Variables {
    static int age=20;
    float weight=49;
    public void Access() {
        System.out.println("My weight is:"+weight);
        String Name="Manasha";
        System.out.println("My Name is:"+Name);


    }

    public static void main(String[] args){
        System.out.println("My age is:"+20);
        String Department="CSE";
        System.out.println("My Department is:"+Department);
        Variables vv = new Variables();
        vv.Access();








    }
}
