/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package enginneringpoint;

/**
 *
 * @author REGIDOR_CPE113
 */
public class EngineeringPointClass {
    private double X;
    private double Y;
   
    void Set_X( double x){
        this.X=x;
    }
        void Set_Y (double y){
            this.Y=y;
    }
        double get_X(){
            return this.X;
        }
        double get_Y(){
            return this.Y;
        }
public EngineeringPointClass(){
}  
        public EngineeringPointClass(double x, double y) {
        this.X=x;
        this.Y=y;
 }
   double calculateDistance(EngineeringPointClass point){
       return Math.sqrt(Math.pow((point.X - this.X), 2) + Math.pow((point.Y - this.Y), 2));

   }
double calculateSlope(EngineeringPointClass point){
   return (point.Y - this.Y) / (point.X - this.X);
}
}


