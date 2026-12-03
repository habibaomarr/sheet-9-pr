
package javaapplication55;

public class bicycle extends vehicle{
    private boolean hasBasket;
    public bicycle (String brand , boolean hasBasket){
        super(brand);
        this.hasBasket=hasBasket ;
        
    }
    public boolean ishasBasket(){
        return hasBasket;
    }
    @override
    public String getSpecs (){
        return super.getSpecs()+"hasBasket "+hasBasket;
       
    }
    }

