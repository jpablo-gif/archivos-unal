import java.awt.Point;
import java.util.ArrayList;
import java.util.List;
public class DemoShapes{
    public static void main(String[] args){
        Shape s1 = new Circle(5,7);
        Shape s2 = new Rectange(0,10,5);
        Shape s3 = new Triangle(2, new ArrayList<>( List.of(new Point(0,0), new Point(4,0),new Point(0,3))));
        System.out.println(s1+" area= "+s1.area());
        System.out.println(s2+" area= "+s2.area());
        System.out.println(s3+" area=  "+s3.area());


    for (Shape s: List.of(s1,s2,s3)){
        s.resize(1.5);
        s.move(2);
        System.out.println("After resize+move "+s+" area= "+ s.area());
        }
    }    
}