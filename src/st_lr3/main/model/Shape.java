package st_lr3.main.model;

public abstract class Shape implements Drawable{
    private String shapeColor;

    public Shape(String shapeColor){
        if (shapeColor == null || shapeColor.isEmpty()) {
            throw new IllegalArgumentException("Shape color can't be empty or null");
        }
        this.shapeColor = shapeColor;
    }
    public String getShapeColor() {
        return shapeColor;
    }
    public void setShapeColor(String shapeColor) {
        if (shapeColor == null || shapeColor.isEmpty()) {
            throw new IllegalArgumentException("Shape color can't be empty or null");
        }
        this.shapeColor = shapeColor;
    }

    public abstract double calcArea();

    @Override
    public String toString(){
        return "Shape[color=" + shapeColor + "]";
    }
}
