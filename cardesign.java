

import java.util.*;



class cars{

  String name ;


  String  model;



 static int count = 0;



 cars (String name ,  String model ){

this.name = name;

this.model= model;

 count++;

System.out.println("You have created a car model :"+ model);


 }



}

 class cardesign{



    public static void main (String[] args ){

  cars car1 = new cars ("toyota ", "lang crusier ");
  cars car2  = new cars ("bmw ", "x8 ");


System.out.println("total amount of cars "+ cars.count);







    }
}




