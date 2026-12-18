# meta-robot

Yocto layer (wrynose) for the drivebot robot on Raspberry Pi 4. Recipes only;
application source lives in https://github.com/singaravela45/drivebot-app.

Depends on: openembedded-core, meta-openembedded (meta-oe, meta-python), meta-raspberrypi.

| Recipe | Installs |
|--------|----------|
| robot-controller | `/usr/bin/robot-controller` + `robot-controller.service` (port 5000) |
| robot-web | `/usr/share/robot-web/` + `robot-web.service` (port 8080) |
| robot-wifi | wlan0 config (WIFI_SSID, WIFI_PSK, WIFI_COUNTRY from local.conf) |
| rpi-config bbappend | PWM overlay in config.txt |
| robot-image | image with all of the above |

Build: `bitbake-layers add-layer ../meta-robot && bitbake robot-image`