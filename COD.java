class rectangle{
   double length;
   double width;
   
   void setDimensions(double l,double w){
      length=l;
      width=w;
      }
  
   double calculateArea(){
      return length*width;
      }
  
   void displayDetails(){
      System.out.println("length"+length+"width"+width);
      System.out.println("area"+calculateArea());
      }
   }

public class COD{
   public static void main(String[]args){
      rectangle rect1=new rectangle();
      rect1.setDimensions(25.72,72.17);
      rectangle rect2=new rectangle();
      rect1.setDimensions(13.18,12.16);
      System.out.println("details of rect 1");
         rect1.displayDetails();
      System.out.println("details of rect 2");
         rect2.displayDetails();
     }
}