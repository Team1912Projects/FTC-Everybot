package org.firstinspires.ftc.teamcode.commands;
import com.seattlesolvers.solverslib.command.CommandBase;

import org.firstinspires.ftc.teamcode.subsystems.Shooter;


public class RunShooter extends CommandBase {
    public RunShooter(){
        addRequirements(Shooter.INSTANCE);
    }


    @Override
    public void initialize() {}

    @Override
    public void execute() {
        Shooter.INSTANCE.shooterOn();
        Shooter.INSTANCE.kickeron();
    }

    @Override
    public void end(boolean interrupted) {
        Shooter.INSTANCE.shooterOff();
        Shooter.INSTANCE.kickeroff();
    }

    @Override
    public boolean isFinished() {
        return false;
    }


}
