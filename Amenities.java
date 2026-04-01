public class Amenities{
String name; double price;int qty;double discount;double finalPrice;
Amenities(String name,int qty,double price,double discount){
    this.discount = discount;
    this.name = name;
    this.price = price;
    this.qty = qty;
    this.finalPrice = (qty * price) - ((qty * price) * (discount / 100));
}
public void setName(String name) {
    this.name = name;
}
public void setPrice(double price) {
    this.price = price;
    this.finalPrice = (this.qty*this.price) - ((this.qty*this.price)*(discount/100));
}
public void setQty(int qty) {
    if(qty!=0)
    this.qty = qty;
    else System.out.println("Services Availed must not be zero!");
}
public String getName() {
    return name;
}
public double getPrice() {
    return price;
}
public double getFinalPrice(){
    return finalPrice;
}
}