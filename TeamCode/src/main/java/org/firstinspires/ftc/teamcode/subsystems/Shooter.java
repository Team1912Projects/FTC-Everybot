package org.firstinspires.ftc.teamcode.subsystems;


import com.qualcomm.robotcore.hardware.HardwareMap;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.utils.PIDController;
import org.firstinspires.ftc.teamcode.utils.SimpleMotorFeedforward;
import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.utils.Constants;


import com.seattlesolvers.solverslib.command.SubsystemBase;
import com.seattlesolvers.solverslib.hardware.motors.Motor;


public class Shooter extends SubsystemBase {

    Robot robot;
    Constants constants;
    public Shooter() {}
    public static final Shooter INSTANCE = new Shooter();

    public void init(Robot robot){
        this.robot = robot;
        this.robot.shooterMotor.setInverted(false);
        this.robot.shooterMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        this.robot.shooterMotor.setRunMode(Motor.RunMode.RawPower);

        this.robot.kickerMotor.setInverted(false);
        this.robot.kickerMotor.setZeroPowerBehavior(Motor.ZeroPowerBehavior.BRAKE);
        this.robot.kickerMotor.setRunMode(Motor.RunMode.RawPower);
        constants.setPID();
        constants.setFF();
        stop();
    }
    public void stop() {
        constants.RPM = 0;
        constants.setRPM();
    }
    public void log() {
        double pow = robot.shooterMotor.getVelocity();
        robot.telemetry.addData("Shooter target RPN:", constants.RPM);
        robot.telemetry.addData("Shooter :", constants.RPM);
        robot.telemetry.addData("Shooter motor vel:", pow);
    }

    public void shooterOn() {
        constants.RPM = constants.TARGET_RPM;
    }
    public void shooterOff() {
        constants.RPM = 0;
        constants.setRPM();
        robot.shooterMotor.setVelocity(0);
    }

    public void kickeron() {
        robot.kickerMotor.setVelocity(constants.KICKERON);
    }
    public void kickeroff() {
        robot.kickerMotor.setVelocity(constants.KICKEROFF);
    }
}
