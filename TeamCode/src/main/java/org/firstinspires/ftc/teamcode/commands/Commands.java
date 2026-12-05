package org.firstinspires.ftc.teamcode.commands;
import org.firstinspires.ftc.teamcode.Robot;

import com.seattlesolvers.solverslib.command.Command;
import com.seattlesolvers.solverslib.command.ConditionalCommand;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.ParallelCommandGroup;
import com.seattlesolvers.solverslib.command.SequentialCommandGroup;
import com.seattlesolvers.solverslib.command.WaitCommand;
import com.seattlesolvers.solverslib.pedroCommand.FollowPathCommand;


public class Commands {
    private static final Robot robot = Robot.get();
    //public static Command If(Command toRunTrue, Command toRunFalse, BooleanSupplier b) {
     //   return new ConditionalCommand(toRunTrue, toRunFalse, b);
    }

