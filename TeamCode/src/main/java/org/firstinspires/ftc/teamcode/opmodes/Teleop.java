package org.firstinspires.ftc.teamcode.opmodes;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import com.seattlesolvers.solverslib.command.Commands;
import com.seattlesolvers.solverslib.command.InstantCommand;
import com.seattlesolvers.solverslib.command.button.Button;
import com.seattlesolvers.solverslib.command.button.GamepadButton;
import com.seattlesolvers.solverslib.gamepad.GamepadEx;
import com.seattlesolvers.solverslib.gamepad.GamepadKeys;
import com.seattlesolvers.solverslib.command.CommandScheduler;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Robot;
import org.firstinspires.ftc.teamcode.commands.rampDown;
import org.firstinspires.ftc.teamcode.commands.rampUp;
import org.firstinspires.ftc.teamcode.commands.rampPollen;
import org.firstinspires.ftc.teamcode.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Odometry;
import org.firstinspires.ftc.teamcode.subsystems.PinPoint;
import org.firstinspires.ftc.teamcode.commands.IntakeIn;
import org.firstinspires.ftc.teamcode.commands.RunShooter;

@TeleOp
public class Teleop extends OpMode{

    private Robot robot;
    final private ElapsedTime teleopTimer = new ElapsedTime();
    final private ElapsedTime blinkTimer = new ElapsedTime();
    boolean endGameWarning = false;
    private boolean FIELD_CENTRIC;
    private GamepadEx driverOp;

    @Override
    public void init() {
        robot = new Robot(hardwareMap, telemetry);

        driverOp = new GamepadEx(gamepad1);


        telemetry.addData(">", "Initializing hardware.");
        telemetry.update();
        //Drive.INSTANCE.init(robot);
        Shooter.INSTANCE.init(robot);
        Intake.INSTANCE.init(robot);
        PinPoint.INSTANCE.init(robot);
        Odometry.INSTANCE.teleinit();
        telemetry.addData(">", "Initialization complete.");
        telemetry.update();

        //GAMEPAD BINDINGS
        driverOp.getGamepadButton(GamepadKeys.Button.X)
                .whenActive(new IntakeIn());

      /*  driverOp.getGamepadButton(GamepadKeys.Button.Y)
                .whenPressed(new rampDown());

        driverOp.getGamepadButton(GamepadKeys.Button.B)
                .whenPressed(new rampPollen());

        driverOp.getGamepadButton(GamepadKeys.Button.A)
                .whenPressed(new rampUp());*/

        driverOp.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
                .whenActive(new RunShooter());

        // double drive = -squareInput(driverOp.getLeftY());
        // double strafe = -squareInput(driverOp.getLeftX());
        // double turn = -squareInput(driverOp.getRightX());
        //Drive.INSTANCE.moveRobot(drive, strafe, turn);
        // telemetry.addData("Drive: ","powers: %5.2f / %5.2f / %5.2f",drive,strafe,turn);

    }

    /*
     * Code to run REPEATEDLY after the driver hits INIT, but before they hit PLAY
     */
    @Override
    public void init_loop() {
    }

    /*
     * Code to run ONCE when the driver hits PLAY
     */
    @Override
    public void start() {
        teleopTimer.reset();
        endGameWarning = false;
    }

    /*
     * Code to run REPEATEDLY after the driver hits PLAY but before they hit STOP
     */
    @Override
    public void loop() {
        CommandScheduler.getInstance().run();
        Shooter.INSTANCE.setRPM();
        PinPoint.INSTANCE.logPose();

        if (teleopTimer.seconds() >= 80. & teleopTimer.seconds() <= 90.) {
            if (! endGameWarning) {
                blinkTimer.reset();
                endGameWarning = ! endGameWarning;
            }
            if (Math.round(blinkTimer.seconds()) % 2 == 1) {
                gamepad1.rumble(250);
            }
        }
        /*if (driverOp.getButton(GamepadKeys.Button.RIGHT_BUMPER)) {
            //CommandScheduler.getInstance().schedule(new InstantCommand(() -> Intake.INSTANCE.intakeIn()));
            //Intake.INSTANCE.intakeIn();
            telemetry.addLine("Intake On");
            telemetry.addData("speed",robot.intakeMotor.get());
        }
        else{Intake.INSTANCE.intakeOff();
        }*/
        if (driverOp.getButton(GamepadKeys.Button.Y)) {
            telemetry.addLine("Ramp: down");

        } else if (driverOp.getButton(GamepadKeys.Button.B)) {
            telemetry.addLine("Ramp: pollen");

        } else if (driverOp.getButton(GamepadKeys.Button.A)) {
            telemetry.addLine("Ramp up");

        }else {
            telemetry.addLine("Ramp: up");
        }

        if (driverOp.getButton(GamepadKeys.Button.LEFT_BUMPER)) {
            FIELD_CENTRIC = ! FIELD_CENTRIC;
        }

        if (!FIELD_CENTRIC) {
            // optional fourth parameter for squared inputs
            robot.drive.driveRobotCentric(
                    -driverOp.getLeftX(),
                    -driverOp.getLeftY(),
                    -driverOp.getRightX(),
                    false
            );
        } else {
            // optional fifth parameter for squared inputs
            robot.drive.driveFieldCentric(
                    driverOp.getLeftX(),
                    driverOp.getLeftY(),
                    driverOp.getRightX(),
                    PinPoint.INSTANCE.getPose2d().getHeadingDegrees(),
                    false
            );
        }
        telemetry.addData("FieldCentric: ",FIELD_CENTRIC);

        /*GAMEPAD BINDINGS
        driverOp.getGamepadButton(GamepadKeys.Button.X)
                .whenActive(new IntakeIn());

        driverOp.getGamepadButton(GamepadKeys.Button.Y)
                        .whenPressed(new rampDown());



        driverOp.getGamepadButton(GamepadKeys.Button.B)
                        .whenPressed(new rampPollen());

        driverOp.getGamepadButton(GamepadKeys.Button.A)
                        .whenPressed(new rampUp());

        driverOp.getGamepadButton(GamepadKeys.Button.RIGHT_BUMPER)
                .whenActive(new IntakeIn());

        double drive = -squareInput(driverOp.getLeftY());
        double strafe = -squareInput(driverOp.getLeftX());
        double turn = -squareInput(driverOp.getRightX());
        Drive.INSTANCE.moveRobot(drive, strafe, turn);
        telemetry.addData("Drive: ","powers: %5.2f / %5.2f / %5.2f",drive,strafe,turn); */



    }
    public double squareInput(double input) {
        return Math.copySign(input * input, input);
    }






}