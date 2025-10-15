public class Market extands Plot{

String name;
Market(int r, int c, boolean isAvailable,double price,PlotType type,Shape shape,String name){
String id= String.format("%d-%3d ",r,c);
this.isAvailable=isAvailable;
this.price=price;
this.type=type;
this.name=name;



}







}