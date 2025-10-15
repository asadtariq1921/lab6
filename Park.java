public class Park extands Plot{

String name;
double front;
double back;
double depth;
Park(int r, int c, boolean isAvailable,double price,PlotType type,Shape shape,String name){
String id= String.format("%d-%3d ",r,c);
this.isAvailable=isAvailable;
this.price=price;
this.type=type;
this.name=name;



}
@Override
double calculateArea(){
return ((front + back) ÷ 2) × depth);
}








}