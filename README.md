# meta-robot

Yocto layer for **Drivebot**, a four-wheel Raspberry Pi 4 robot that you drive from a phone or laptop browser on the same Wi-Fi network. The image boots straight into the motor controller and the web page, with no setup after flashing.

**Documentation:** https://singaravela45.github.io/meta-robot/

## What is in this repository

| Path | Purpose |
|---|---|
| `conf/layer.conf` | Layer configuration (targets the `wrynose` release) |
| `recipes-robot/` | `robot-controller` and `robot-web` recipes and systemd units |
| `recipes-connectivity/robot-wifi/` | Wi-Fi configuration taken from the build config |
| `recipes-core/images/robot-image.bb` | The Drivebot image |
| `kas-robot.yml` | kas configuration: machine, layers, distro and image |
| `kas-wifi.yml.example` | Template for your local, untracked Wi-Fi settings |
| `docs/` | Sphinx documentation sources |

The application code (robot controller and web page) lives in a separate repository: [drivebot-app](https://github.com/singaravela45/drivebot-app).

## Quick start

```bash
git clone https://github.com/singaravela45/meta-robot.git
cd meta-robot
pip install kas            # use a virtual environment on Ubuntu 24.04
cp kas-wifi.yml.example kas-wifi.yml
# edit kas-wifi.yml: WIFI_SSID, WIFI_PSK (64-character hex), WIFI_COUNTRY
kas build kas-robot.yml:kas-wifi.yml
```

The image is written to `build/tmp/deploy/images/raspberrypi4-64/robot-image-raspberrypi4-64.rootfs.wic.bz2`. Flash it to a microSD card, boot the Pi, and open `http://<PI_IP_ADDRESS>:8080` from a device on the same network.

Full steps for flashing, wiring, the HTTP API, configuration and troubleshooting are in the [documentation](https://singaravela45.github.io/meta-robot/).

## Build summary

| Setting | Value |
|---|---|
| Machine | `raspberrypi4-64` |
| Distribution | `poky` |
| Yocto release | `wrynose` |
| Image | `robot-image` |
| Init system | systemd |

## Important notes

- Never commit `kas-wifi.yml`; it holds your Wi-Fi credentials.
- The development image has an empty root password and an SSH server, and the web page has no login. Use it only on a trusted home or lab network, and read the security section of the documentation before sharing the robot.

## Building the documentation locally

```bash
python3 -m venv ~/.venvs/sphinx && source ~/.venvs/sphinx/bin/activate
pip install -r docs/requirements.txt
sphinx-build -W -b html docs docs/_build/html
```
