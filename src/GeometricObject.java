public class GeometricObject {

    private String color;
    private boolean filled; 
    private java.util.Date createdDate; 

    public GeometricObject() {
        color = "white";
        filled = false;
        createdDate = new java.util.Date();
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isFilled() {
        return filled;
    }

    public void setFilled(boolean filled) {
        this.filled = filled;
    }

    public java.util.Date getCreatedDate() {
        return createdDate;
    }

    @Override
    public String toString() {
        return "GeometricObject{" +
                "color='" + color + '\'' +
                ", filled=" + filled +
                ", createdDate=" + createdDate;
                }    
}                            
