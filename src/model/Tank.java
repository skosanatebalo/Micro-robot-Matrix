package model;
public class Tank {

    private Position position;
    private Direction direction;
    private World world;

    public Tank(Position position, Direction direction, World world){
        this.direction = direction;
        this.position = position;
        this.world = world;
    }

    public void moveForward(){
        int x = position.getX();
        int y = position.getY();

        int newX = x;
        int newY = y;

        switch (direction){
            case NORTH:
                newY = y + 1;
                break;
            case SOUTH:
                newY = y - 1;
                break;
            case EAST:
                newX = x + 1;
                break;
            case WEST:
                newX = x - 1;
                break;
        }

        Position newPosition = new Position(newX, newY);

        if (world.isInside(newPosition)){
            position = newPosition;
            System.out.println("The Tank has moved forward");
        }
    }

    public Position getPosition(){
        return position;
    }
    public void turnRight() {
    switch (direction) {
        case NORTH:
            direction = Direction.EAST;
            break;
        case EAST:
            direction = Direction.SOUTH;
            break;
        case SOUTH:
            direction = Direction.WEST;
            break;
        case WEST:
            direction = Direction.NORTH;
            break;
    }
    
    }
    public void turnLeft() {
    switch (direction) {
        case NORTH:
            direction = Direction.WEST;
            break;
        case WEST:
            direction = Direction.SOUTH;
            break;
        case SOUTH:
            direction = Direction.EAST;
            break;
        case EAST:
            direction = Direction.NORTH;
            break;
    }
}
}