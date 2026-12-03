
package javaapplication55;

public class vehicle {
    protected String brand ;
    public vehicle (String brand){
        this.brand=brand;
           }
    protected String getSpecs() {
        return "brand "+ brand ;
    }
}
