
package javaapplication55;

public class JavaApplication55 {

    public static void inspectVehicle(vehicle v) {
       if(v == null){
           System.out.println("unknown vehicle ");
           return;
       }
       System.out.println("specs "+ v.getSpecs());
       if (v instanceof car){
           car c = (car)
                   v;
           System.out.println("specific number of doors  "+c.getNumdoors());
       }
       else if (v instanceof bicycle){
          bicycle b  = (bicycle)
                   v;
           System.out.println("specific has basket "+b.ishasBasket());
       }
       else { 
           System.out.println("unknown vehicle type ");
       }
    }
       public static void main(String[] args){
           car car1= new car ( "toyota",4);
           car car2= new car ( "toyota",4);
           bicycle bike = new bicycle("giant",true);
           vehicle genericvehicle = new vehicle("genericbrand");
           inspectVehicle (genericvehicle);
           System.out.println("car1 == car2  "+(car1 == car2));
           System.out.println("car1.equals(car2)+ (car1.equals(car2)));
       }
    }
    

