public class Flower {
    String color;
    String name;
    Double unitPrice;
    public Flower(String color,String name,Double unitPrice){
        this.color=color;
        this.name=name;
        this.unitPrice=unitPrice;
    }
    public String getColor(){
        return color;
    }
    public void setColor(String color){
        this.color= color;
    }
    public String getName(){
        return name;
    }
    public  void setName(String name){
        this.name = name;
    }
    public Double getUnitPrice(){
        return unitPrice;
    }
    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }
}
