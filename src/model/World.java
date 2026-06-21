package model;
public class World {
    private final int width;
    private final int height;

    public World(int width, int height){
        this.height = height;
        this.width = width;
    }
    public boolean isInside(Position position){
        int x = position.getX();
        int y = position.getY();
        return x >= 0 && x < width && y >= 0 && y < height;
    }
}