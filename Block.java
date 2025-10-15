public class Block{
Plots[][] plots;
String name;



Block(String name,int n){
plots= new Plots[n];

for(int i=0;i<plots.length;i++){
plots[i]= new plot[10+i];
for(int j=0;j<plots[i].length;j++){
if(i==0){
if(j==5){
plots[i][j]= new Plot( i, j,true,,PlotType.PARKING,RECTANGLE);
}
else if(j==4){
plots[i][j]= new CornerPlot( i, j,true,,PlotType.PARKING,RECTANGLE);
}
else{
plots[i][j]= new Plot( i, j,true,,PlotType.RES_5_MARLA,RECTANGLE);
}
}
else if(i==1){
plots[i][j]= new Plot( i, j,true,,PlotType.RES_10_MARLA,RECTANGLE);
}
else if(i==2){
plots[i][j]= new Plot( i, j,true,,PlotType.RES_1_KANAL,TRAPEZOID);
}
else if(i==3){
plots[i][j]= new Plot( i, j,true,,PlotType.COMM_SHOP,RECTANGLE);
}
else{
plots[i][j]= new Plot( i, j,true,,PlotType.COMM_OFFICE,RECTANGLE);
}
}



}





}





}