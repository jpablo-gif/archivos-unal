public abstract  class Shape{
    protected int position;

    protected Shape(int position){
        this.position=position;
    }

    public void move(int delta){
        this.position += delta;
    }

    public abstract void resize(double factor);
    
    public abstract double area();

    @Override
    public String toString(){
        return getClass().getSimpleName() + "(pos="+position+")";
    }
}