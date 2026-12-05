package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.Intake;

public class rampDown extends CommandBase {

    public rampDown() {
        addRequirements(Intake.INSTANCE);
    }

    @Override
    public void initialize() {}

    @Override
    public void execute() {
        Intake.INSTANCE.rampDown();
    }

    @Override
    public void end(boolean interrupted) {}

    @Override
    public boolean isFinished() {
        return false;
    }
}
