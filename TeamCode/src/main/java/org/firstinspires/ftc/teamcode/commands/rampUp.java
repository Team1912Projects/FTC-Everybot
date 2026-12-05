package org.firstinspires.ftc.teamcode.commands;

import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.Intake;

public class rampUp extends CommandBase {

    public rampUp() {
        addRequirements(Intake.INSTANCE);
    }

    @Override
    public void initialize() {}

    @Override
    public void execute() {
        Intake.INSTANCE.rampUp();
    }

    @Override
    public void end(boolean interrupted) {}

    @Override
    public boolean isFinished() {
        return false;
    }
}
