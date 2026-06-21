import model.*;
import command.*;
public class Main {
    public static void main(String[] args){

        World world = new World(10, 10);
        Position position = new Position(5, 5);
        Direction direction = Direction.NORTH;

        Tank tank = new Tank(position, direction, world);

        Command c1 = new MoveCommand(tank);
        Command c2 = new TurnRightCommand(tank);
        Command c3 = new MoveCommand(tank);

        c1.execute(); // move north
        c2.execute(); // turn east
        c3.execute(); // move east
    }
}