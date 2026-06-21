package command;

import model.Tank;
public class CommandFactory {

    public static Command create(String command, Tank tank) {

        switch (command.toUpperCase()) {

            case "MOVE":
                return new MoveCommand(tank);

            case "LEFT":
                return new TurnLeftCommand(tank);

            case "RIGHT":
                return new TurnRightCommand(tank);

            default:
                throw new IllegalArgumentException("Unknown command: " + command);
        }
    }
}