
package javaapplication55;

public class car extends vehicle {
    private int numDoors;
    public car ( String brand , int numDoors){
        super(brand);
        this.numDoors=numDoors;
        
    }
    public int getNumdoors (){
        return numDoors;
    }
    @override
    public String getSpecs(){
        return super.getSpecs()+ "doors "+numDoors;
    }
    @override
    public boolean equals(objects 0){
        if ( this==0)
            return true;
        if ( 0==null || getClass() !=0.getClass())
            return false;
             car car = (car) 0;
             return numDoors == car.numDoors && objects.equls(brand , car.brand);
    }
}
s