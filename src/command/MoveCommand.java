package command;

import model.Tank;

public class MoveCommand implements Command {

    private Tank tank;

    public MoveCommand(Tank tank) {
        this.tank = tank;
    }

    @Override
    public void execute() {
        tank.moveForward();
    }
}