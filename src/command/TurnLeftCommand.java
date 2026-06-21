package command;

import model.Tank;
public class TurnLeftCommand implements Command{
    private Tank tank;

    public TurnLeftCommand(Tank tank){
        this.tank = tank;
    }

    @Override
    public void execute(){
        tank.turnLeft();
    }
}