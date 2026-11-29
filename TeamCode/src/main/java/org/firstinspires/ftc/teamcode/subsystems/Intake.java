package org.firstinspires.ftc.teamcode.subsystems;

import com.seattlesolvers.solverslib.command.SubsystemBase;
import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.utils.Constants;

public class Intake extends SubsystemBase {
    Robot robot;
    Constants constants;
    public static final Intake INSTANCE = new Intake();
    private Intake() { }
    public Intake(Robot robot) {
        this.robot = robot;
    }
    public void intakeIn(){
        robot.intakeMotor.setVelocity(constants.INTAKEON);
    }

    public void intakeOut(){
        robot.intakeMotor.setVelocity(constants.INTAKEOUT);
    }

    public void intakeStowFlower(){
        robot.intakeMotor.setTargetPosition(constants.STOWFLOWER);
    }

    public void intakeOff(){robot.intakeMotor.setVelocity(constants.INTAKEOFF);}
    public void rampDown() {
        double x = robot.rampServoLeft.get();
        robot.rampServoLeft.set(x + constants.RAMPDOWN);

        x = robot.rampServoRight.get();
        robot.rampServoRight.set(x + constants.RAMPDOWN);

    }
    public void rampUp() {
        double x = robot.rampServoLeft.get();
        robot.rampServoLeft.set(x - constants.RAMPUP);

        x = robot.rampServoRight.get();
        robot.rampServoRight.set(x - constants.RAMPUP);
    }

    public void rampPollen() {
        double x = robot.rampServoLeft.get();
        robot.rampServoLeft.set(x + constants.RAMPPOLLEN);

        x = robot.rampServoRight.get();
        robot.rampServoRight.set(x + constants.RAMPPOLLEN);
    }

    public void init(Robot robot) {

        this.robot = robot;
        robot.intakeMotor.setInverted(false);
    }


}
