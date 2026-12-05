package org.firstinspires.ftc.teamcode.commands;


import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.Intake;

public class IntakeIn extends CommandBase {

    public IntakeIn(){

        addRequirements(Intake.INSTANCE);

    }

    @Override
    public void initialize() {}

    @Override
    public void execute() {
        Intake.INSTANCE.intakeIn();
    }

    @Override
    public void end(boolean interrupted) {
        Intake.INSTANCE.intakeOff();
    }

    @Override
    public boolean isFinished() {
        return true;
    }

}
