# Limitations, security and next steps

The robot is built for a trusted home or lab network and is not safe to expose to the internet as it stands.

## Security

:::{warning}
- The web page has no login. Anyone on the same Wi-Fi network can drive the robot.
- The controller listens on all interfaces by default. Setting `ROBOT_HOST=127.0.0.1` in `robot-controller.service` limits it to the web app.
- The development image has an empty root password and an SSH server. Remove `empty-root-password`, `allow-empty-password` and `allow-root-login` from `kas-robot.yml` before giving the robot to anyone else.
- The controller runs as root because `/dev/gpiochip0` needs it.
:::

## Limitations

- The 3-second watchdog only covers lost commands. If the Pi crashes while a motor is running, the L298N keeps its last state. A hardware cut-off is not part of this design.
- Several people can send commands at once; the last command sent will be executed.

## Possible next steps

- Bind the controller to localhost and add a password to the web page.
- Run both services as an unprivileged user with udev rules for GPIO access.
- Add PWM speed control: enable the PWM overlay, drive ENA and ENB, and add a speed slider to the web page.
- Add obstacle detection with the HC-SR04 if it is wanted later.
