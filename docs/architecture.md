# Architecture and application

![Drivebot architecture](images/architecture.png)

A command travels from the browser to the web app, then to the controller on localhost, and the controller sets the L298N pins. The web app holds no hardware access. The browser never talks to port 5000, and only the controller touches the GPIO pins.

## Application (`drivebot-app`)

The repository holds two independent Python programs, one directory each. The Yocto recipes pin it at a commit on the `main` branch so the build is reproducible.

```text
drivebot-app/
├── LICENSE
├── README.md
├── robot
│   └── robot_controller.py
└── web
    ├── app.py
    └── static
        └── index.html
```

## Robot controller (`robot/robot_controller.py`)

It listens on port 5000 and turns commands into motor movement.

- Direction pins IN1 to IN4 are set through libgpiod 2.x (`/dev/gpiochip0`).
- Speed is not controlled: ENA and ENB stay on their L298N jumpers, so the motors always run at full speed.
- A watchdog thread checks every 0.1 s and stops the motors if no command arrives for 3 seconds.
- Repeated identical commands only refresh the watchdog, so the motors are not rewritten 2 times a second.
- On SIGTERM or SIGINT it stops the motors and releases the GPIO lines.

## Web application (`web/app.py`, `web/static/index.html`)

It listens on port 8080, serves the control page and forwards movement commands to the controller (default `127.0.0.1:5000`).

- Hold a button to move; release, or lose the connection, to stop.
- While a button is held, the page resends the command every 500 ms to keep the 3 s watchdog fed.
- Arrow keys or WASD work as buttons; space stops.
- If the controller cannot be reached, the page shows "robot unreachable".

## HTTP API

| Where | Request | Body | Reply |
|---|---|---|---|
| Web app, port 8080 | `GET /` | none | The control page |
| Web app, port 8080 | `POST /api/move` | `{"command": "forward"}` | `{"command": "forward"}` |
| Controller, port 5000 | `POST /move` | `{"command": "forward"}` | `{"command": "forward"}` |

Valid commands are `forward`, `backward`, `left`, `right` and `stop`. An unknown command or bad JSON returns HTTP 400 with an error message.
