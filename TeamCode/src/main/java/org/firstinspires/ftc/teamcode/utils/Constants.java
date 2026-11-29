package org.firstinspires.ftc.teamcode.utils;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.Robot;

public class Constants {
    Robot robot;

    //SHOOTER
    PIDController pidc = new PIDController(0, 0, 0);
    SimpleMotorFeedforward ff = new SimpleMotorFeedforward(0, 0, 0);

    public double kP = 0.007;
    public double kI = 0.0;
    public double kD = 0.0;
    public double kS = 0.00;
    public double kV = 0.000;
    public double kA = 0.0;
    public double RPM = 0.0;

    public static int TICKS_PER_REV = 28;
    public static double VEL_SCALE = 1.;
     public static double TARGET_RPM = 1700.;

    public void setPID() {
        pidc.setPID(kP, kI, kD);
    }
    public void setFF() {
        ff.setKs(kS);
        ff.setKv(kV);
        ff.setKa(kA);
    }

    public void setRPM() {
        double TARGET_VEL = RPM * TICKS_PER_REV * VEL_SCALE / 60;
        pidc.setSetpoint(TARGET_VEL);
        double feedback = pidc.calculate(robot.shooterMotor.getVelocity());
        double feedfw = ff.calculate(TARGET_VEL);
        robot.shooterMotor.setVelocity(pidc.clamp(feedfw+feedback,-1.,1.));
    }
    public double[] getVels() {
        double[] vals = {0.,0.,0.,0.};
        vals[0] = robot.shooterMotor.getVelocity();
        vals[2] = robot.shooterMotor.getCurrent(CurrentUnit.AMPS);
        return vals;
    }
    public double[] getOuts() {
        double[] vals = {0.,0.,0.,0.};
        double TARGET_VEL = RPM * TICKS_PER_REV * VEL_SCALE / 60;
        pidc.setSetpoint(TARGET_VEL);
        vals[0] = pidc.calculate(robot.shooterMotor.getVelocity());
        vals[1] = ff.calculate(TARGET_VEL);
        vals[2] = vals[0]+vals[1];
        vals[3] = TARGET_VEL;
        return vals;
    }

    //KICKER
    public int KICKERON = 2;
    public int KICKEROFF = 0;

    //INTAKE
    public int INTAKEON = 2;
    public int INTAKEOUT = -2;
    public int INTAKEOFF = 0;
    public int STOWFLOWER = 0;

    //RAMP
    public int RAMPDOWN = -5;
    public double RAMPPOLLEN = -2.5;
    public int RAMPUP = 0;



}
