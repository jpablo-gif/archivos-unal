public class Circle extends Shape{
    private int radius;

    public Circle(int position, int radius){
        super(position);
        if(radius <=0) throw new IllegalArgumentException("radio invalido");
        this.radius = radius;
    }
@Override
    public void resize(double factor){
        if (factor<0) throw new IllegalArgumentException("factor invalido");
        this.radius=Math.max(0,(int) Math.round(this.radius*factor));
    }
@Override
public double area(){
    return Math.PI*Math.pow(radius,2);
} 
@Override
public String toString(){
    return super.toString() + "r= "+ radius;
}
}