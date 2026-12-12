public class Rectange extends Shape{
    private double large;
    private double broad;

    public Rectange(int position, double large,double broad){
        super(position);
        if(large<0 || broad<0)throw new IllegalArgumentException("no se aceptan negativos como area");
        this.large=large;
        this.broad=broad;
    }
    @Override
    public void resize(double factor){
        if (factor<0) throw new IllegalArgumentException("factor invalido");
        this.large = Math.max(0, this.large * factor);
        this.broad = Math.max(0, this.broad * factor);
    }
    @Override
    public double area(){
        return large*broad;
    }
    @Override
    public String toString(){
        return super.toString()+" largo: "+large+" ancho: "+broad;
    }
}