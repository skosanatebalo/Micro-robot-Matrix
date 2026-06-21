package command;

import model.Tank;
public class TurnRightCommand implements Command{
    private Tank tank;

    public TurnRightCommand(Tank tank){
        this.tank = tank;
    }
    @Override
    public void execute(){
        tank.turnRight();
    }
}