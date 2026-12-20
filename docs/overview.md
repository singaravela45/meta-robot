# Overview

Drivebot is a four-wheel Raspberry Pi 4 robot that you drive from a phone or laptop browser on the same Wi-Fi network. A custom Yocto image ("wrynose" release) boots straight into the motor controller and the web page, with no setup after flashing.

## Features

- Forward, backward and pivot turns (left and right), using hold-to-move buttons.
- Safety stop: the motors stop if no command arrives for 3 seconds.
- Web page hosted on the Pi for controlling the robot.

## Decisions

- Obstacle detection (HC-SR04) is not part of this project.
- PWM speed control is left for a later step; the motors run at full speed for now.
- Both programs are Python 3, using only the standard library plus libgpiod.
- Application code and Yocto recipes are in separate repositories: `drivebot-app` and `meta-robot`.

## Repositories

| Repository | Holds |
|---|---|
| [`drivebot-app`](https://github.com/singaravela45/drivebot-app) | Robot controller and web page source |
| [`meta-robot`](https://github.com/singaravela45/meta-robot) | Yocto layer: recipes, systemd units, kas config and documentation |
