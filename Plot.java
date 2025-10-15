public class Plot{
String id;
boolean isAvailable;
double price;
PlotType type;
Shape shape;
double width;
double length;

//double depth1;
//double depth2;
//double width1;
//double width2;
//double front 
//double back

Plot(int r, int c, boolean isAvailable,PlotType type,Shape shape){
String id= String.format("%d-%3d ",r,c);
this.isAvailable=isAvailable;
setPrice(type);
this.type=type;



}

void setPrice(PlotType type){
if(type==RES_5_MARLA){
this.price=4000000;
}
else if(type==RES_10_MARLA){
this.price=7500000;
}
else if(type==RES_1_KANAL){
this.price=14000000;
}
else if(type==COMM_SHOP ){
this.price=3000000;
}
else if(type==COMM_OFFICE){
this.price=5,000,000;
 }
else {
this.price=200000;
}





}
double calculateArea(){
return w*d;
}





@override
public String toString(){
return String.format("%s %b %.2f %s %s ",id,isAvailable,price,type,shape);
}















}