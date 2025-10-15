public class CornerPlot extends plot {

double depth1;
double depth2;
double width1;
double width2;



Plot(int r, int c, boolean isAvailable,double price,PlotType type,Shape shape){
String id= String.format("%d-%3d ",r,c);
this.isAvailable=isAvailable;
this.price=(8/100 * price)+price;
this.type=type;



}
@Override
double calculateArea(){
return ((w₁ × d₁) + (w₂ × d₂));

}










}