<!-- readme.md — Explains TeamCode, lists gamepad controls, and describes how to add robot modes. -->
## TeamCode Module

### Gamepad controls

Select `MainTeleOp` on the Driver Station for match driving. In the tables below, a gate **toggle** means one press opens the gate and the next press closes it. The **release gate** lets game pieces reach the pollen scoring wheel. The elevator has separate **sorting gates** for nectar and pollen.

#### Gamepad 1 — Driving and collecting

| Control | What it does |
| --- | --- |
| Left stick up/down | Drive forward or backward. |
| Left stick left/right | Slide sideways. |
| Right stick left/right | Turn the robot. |
| A | Start the intake rollers in FAST mode to collect game pieces. |
| B | Stop the intake rollers. |
| X | Reverse the intake rollers to clear or release a game piece. |
| Right trigger | Squeeze to boost intake speed while the intake is in FAST mode. |
| Left trigger | Open or close the pollen release gate manually. The automatic shot controls the gate while it runs. |

#### Gamepad 2 — Sorting and scoring

| Control | What it does |
| --- | --- |
| Left stick up/down | Move the elevator. Center the stick to stop it. |
| D-pad left | Toggle the nectar sorting gate. |
| D-pad right | Toggle the pollen sorting gate. |
| A | Start an automatic pollen shot. The release gate opens after the speed ramp finishes and the wheel reaches at least 90% of its target speed. The shot cancels if those conditions are unmet after 3 seconds. |
| Left trigger | Switch the pollen scoring wheel between FAST and IDLE during manual control. IDLE gives the wheel zero power. |
| Left bumper | Stop the pollen scoring wheel. If an automatic shot is running, cancel it and close the release gate. |
| Hold right bumper + move right stick up/down | Increase or decrease the pollen FAST speed setting. |
| Hold right bumper + click right stick | Restore the default pollen FAST speed setting. |

The nectar scoring wheel controls are disabled in `MainTeleOp`. Gamepad 2 can still operate the nectar sorting gate.

### Tuning and practice controls

The controls below apply when their corresponding mode is selected. Autonomous routines run their programmed steps after START.

| Mode | Gamepad | Controls |
| --- | --- | --- |
| ElevatorTuner | 1 | Right stick up/down moves the elevator. The tuner applies 5% power near the stick's center. |
| Pollen Flywheel PIDF Tuner | 1 | A runs the wheel, X stops it, Y cycles through target speeds, and B changes the adjustment size. D-pad left/right selects a speed-control setting and up/down adjusts it. |
| Intake Speed Tuner | 1 | A starts the intake, X stops it, and D-pad left/right lowers or raises the target. |
| IntakeTuner | 1 | Left stick moves and right stick left/right turns. The left and right triggers change their matching intake motor directions. B changes the power step and D-pad left/right lowers or raises power. |
| MecanumFieldOrientedOpMode | 1 | Left stick moves relative to the field and right stick left/right turns the robot. |
| OmniMotor | 1 | Right trigger changes motor direction, B changes the power step, D-pad left/right lowers or raises power, and X resets power to zero. |
| Pollen Shooter Power Tuner | 1 | A starts the wheel, X stops it and closes the release gate, D-pad left/right adjusts speed, and left trigger toggles the gate after the speed ramp. |
| ServoTuner | 1 | Each right-trigger press reverses the test servo direction once. D-pad right/left adds/subtracts 0.10 and up/down adds/subtracts 0.01 from the gate position. |
| Test | 1 | A switches between stopped and FAST. B switches between stopped and reverse. |
| Test2 | 2 | B toggles the nectar release gate and Y toggles the pollen release gate. Left stick up/down moves the elevator. D-pad left/right toggles the nectar/pollen sorting gate. |
| Test3 | 2 | A opens and B closes the nectar release gate. X opens and Y closes the pollen release gate. Left stick up/down moves the elevator. D-pad left/right sets the nectar sorting gate to 0.15/0.30, and up/down closes/opens the pollen sorting gate. |
| Turn Speed Tuner | 1 | Right stick left/right turns in place. D-pad left/right lowers or raises the turn scale. |
| DcMotorPractice (disabled example) | 1 | A selects braking at zero power and B selects coasting at zero power. |
| GamePadPractice (disabled example) | 1 | The Driver Station shows both sticks, A and B, and the sum of the trigger readings. |
| ServoExample (disabled example) | 1 | Hold A to move the position servo to one end of its range and release A to move it back. Hold B to spin the rotation servo and release B to stop. |

To run `DcMotorPractice` or `GamePadPractice` from the Driver Station, replace `@Disabled` with `@TeleOp`.

### Road Runner sample controls

The Road Runner samples live in `TeamCode/drive`, alongside the Android app's `src/main` folder. Their gamepad controls apply if the samples are added to the app and enabled.

| Sample | Gamepad | Controls |
| --- | --- | --- |
| AutomaticFeedforwardTuner | 1 | Y answers yes and starts or continues a test when prompted. B answers no to an optional measurement. |
| DriveVelocityPIDTuner and ManualFeedforwardTuner | 1 | Y switches to manual driving, and B returns to automatic tuning. In manual mode, the left stick moves the robot and the right stick turns it. |
| LocalizationTest | 1 | Left stick moves the robot, and right stick left/right turns it while the estimated position is displayed. |
| MotorDirectionDebugger (disabled sample) | 1 | Hold X for front left, Y for front right, B for rear right, or A for rear left. |
| TrackingWheelLateralDistanceTuner | 1 | Right stick left/right turns the robot. Press Y to finish and display the result. |

## Creating your own OpModes

The easiest way to create your own OpMode is to copy a Sample OpMode and make it your own.

Sample opmodes exist in the FtcRobotController module.
To locate these samples, find the FtcRobotController module in the "Project/Android" tab.

Expand the following tree elements:
 FtcRobotController/java/org.firstinspires.ftc.robotcontroller/external/samples

### Naming of Samples

To gain a better understanding of how the samples are organized, and how to interpret the
naming system, it will help to understand the conventions that were used during their creation.

These conventions are described (in detail) in the sample_conventions.md file in this folder.

To summarize: A range of different samples classes will reside in the java/external/samples.
The class names will follow a naming convention which indicates the purpose of each class.
The prefix of the name will be one of the following:

Basic:  	This is a minimally functional OpMode used to illustrate the skeleton/structure
            of a particular style of OpMode.  These are bare bones examples.

Sensor:    	This is a Sample OpMode that shows how to use a specific sensor.
            It is not intended to drive a functioning robot, it is simply showing the minimal code
            required to read and display the sensor values.

Robot:	    This is a Sample OpMode that assumes a simple two-motor (differential) drive base.
            It may be used to provide a common baseline driving OpMode, or
            to demonstrate how a particular sensor or concept can be used to navigate.

Concept:	This is a sample OpMode that illustrates performing a specific function or concept.
            These may be complex, but their operation should be explained clearly in the comments,
            or the comments should reference an external doc, guide or tutorial.
            Each OpMode should try to only demonstrate a single concept so they are easy to
            locate based on their name.  These OpModes may not produce a drivable robot.

After the prefix, other conventions will apply:

* Sensor class names are constructed as:    Sensor - Company - Type
* Robot class names are constructed as:     Robot - Mode - Action - OpModetype
* Concept class names are constructed as:   Concept - Topic - OpModetype

Once you are familiar with the range of samples available, you can choose one to be the
basis for your own robot.  In all cases, the desired sample(s) needs to be copied into
your TeamCode module to be used.

This is done inside Android Studio directly, using the following steps:

 1) Locate the desired sample class in the Project/Android tree.

 2) Right click on the sample class and select "Copy"

 3) Expand the  TeamCode/java folder

 4) Right click on the org.firstinspires.ftc.teamcode folder and select "Paste"

 5) You will be prompted for a class name for the copy.
    Choose something meaningful based on the purpose of this class.
    Start with a capital letter, and remember that there may be more similar classes later.

Once your copy has been created, you should prepare it for use on your robot.
This is done by adjusting the OpMode's name, and enabling it to be displayed on the
Driver Station's OpMode list.

Each OpMode sample class begins with several lines of code like the ones shown below:

```
 @TeleOp(name="Template: Linear OpMode", group="Linear Opmode")
 @Disabled
```

The name that will appear on the driver station's "opmode list" is defined by the code:
 ``name="Template: Linear OpMode"``
You can change what appears between the quotes to better describe your opmode.
The "group=" portion of the code can be used to help organize your list of OpModes.

As shown, the current OpMode will NOT appear on the driver station's OpMode list because of the
  ``@Disabled`` annotation which has been included.
This line can simply be deleted , or commented out, to make the OpMode visible.



## ADVANCED Multi-Team App management:  Cloning the TeamCode Module

In some situations, you have multiple teams in your club and you want them to all share
a common code organization, with each being able to *see* the others code but each having
their own team module with their own code that they maintain themselves.

In this situation, you might wish to clone the TeamCode module, once for each of these teams.
Each of the clones would then appear along side each other in the Android Studio module list,
together with the FtcRobotController module (and the original TeamCode module).

Selective Team phones can then be programmed by selecting the desired Module from the pulldown list
prior to clicking to the green Run arrow.

Warning:  This is not for the inexperienced Software developer.
You will need to be comfortable with File manipulations and managing Android Studio Modules.
These changes are performed OUTSIDE of Android Studios, so close Android Studios before you do this.
 
Also.. Make a full project backup before you start this :)

To clone TeamCode, do the following:

Note: Some names start with "Team" and others start with "team".  This is intentional.

1)  Using your operating system file management tools, copy the whole "TeamCode"
    folder to a sibling folder with a corresponding new name, eg: "Team0417".

2)  In the new Team0417 folder, delete the TeamCode.iml file.

3)  the new Team0417 folder, rename the "src/main/java/org/firstinspires/ftc/teamcode" folder
    to a matching name with a lowercase 'team' eg:  "team0417".

4)  In the new Team0417/src/main folder, edit the "AndroidManifest.xml" file, change the line that contains
         package="org.firstinspires.ftc.teamcode"
    to be
         package="org.firstinspires.ftc.team0417"

5)  Add:    include ':Team0417' to the "/settings.gradle" file.
    
6)  Open up Android Studios and clean out any old files by using the menu to "Build/Clean Project""