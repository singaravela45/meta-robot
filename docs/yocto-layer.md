# Yocto layer (`meta-robot`)

`meta-robot` holds recipes and configuration only. The layer targets the `wrynose` release and depends on `core`, `openembedded-layer`, `meta-python` and `raspberrypi`.

```text
meta-robot/
├── conf
│   └── layer.conf
├── kas-robot.yml
├── README.md
├── recipes-connectivity
│   └── robot-wifi
│       ├── robot-wifi
│       │   └── 25-wlan.network
│       └── robot-wifi_1.0.bb
├── recipes-core
│   └── images
│       └── robot-image.bb
└── recipes-robot
    ├── robot-controller
    │   ├── robot-controller
    │   │   └── robot-controller.service
    │   └── robot-controller_git.bb
    └── robot-web
        ├── robot-web
        │   └── robot-web.service
        └── robot-web_git.bb
```

## Recipes

| Recipe | Installs | Notes |
|---|---|---|
| `robot-controller` | `/usr/bin/robot-controller`, `robot-controller.service` | Runs as root for `/dev/gpiochip0` access. Needs `python3-gpiod` from meta-python. |
| `robot-web` | `/usr/share/robot-web/` (`app.py`, `static/index.html`), `robot-web.service` | Starts after the controller. |
| `robot-wifi` | `25-wlan.network`, `wpa_supplicant-wlan0.conf` | Takes `WIFI_SSID`, `WIFI_PSK` and `WIFI_COUNTRY` from the build config. The build stops if any of them is missing. |
| `robot-image` | Wi-Fi, controller, web page | Also adds `kernel-modules`, `iproute2` and `iputils-ping`. |

Both application recipes use the same `SRCREV`. To release a change, push to `drivebot-app`, update `SRCREV` in both recipes and rebuild.

Both services are enabled at boot and set to restart 2 seconds after a failure.

## Configuration reference

### Robot controller (`robot/robot_controller.py`)

| Setting | Default | Meaning |
|---|---|---|
| `ROBOT_HOST` (environment) | `0.0.0.0` | Address the controller listens on. Use `127.0.0.1` to accept only the web app. |
| `ROBOT_PORT` (environment) | `5000` | Controller port |
| `WATCHDOG_TIMEOUT_S` | `3.0` | Seconds without a command before the motors stop |
| `GPIO_CHIP` | `/dev/gpiochip0` | GPIO device |
| `PIN_IN1` to `PIN_IN4` | 17, 27, 22, 23 | BCM pins for the L298N direction inputs |
| `INVERT_LEFT`, `INVERT_RIGHT` | `False` | Reverse one side in software instead of rewiring |

The web app waits up to 1 second for the controller to answer.
