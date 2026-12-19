SUMMARY = "Robot motor controller (L298N direction pins via libgpiod)"
DESCRIPTION = "HTTP motor controller from the drivebot-app repository. \
Listens on port 5000, drives the motor direction pins and stops them after 3 s without commands."
HOMEPAGE = "https://github.com/singaravela45/drivebot-app"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=42d8c331b2b3ab473ff75b991a6b55e4"

SRC_URI = " \
    git://github.com/singaravela45/drivebot-app.git;protocol=https;branch=main \
    file://robot-controller.service \
"
SRCREV = "261497681189759b8e8316c177a018715cc59ec8"
PV = "1.0+git"

S = "${UNPACKDIR}/${BP}"

inherit systemd

SYSTEMD_SERVICE:${PN} = "robot-controller.service"
SYSTEMD_AUTO_ENABLE = "enable"

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${S}/robot/robot_controller.py ${D}${bindir}/robot-controller

    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${UNPACKDIR}/robot-controller.service ${D}${systemd_system_unitdir}/robot-controller.service
}

FILES:${PN} += "${systemd_system_unitdir}/robot-controller.service"

RDEPENDS:${PN} = " \
    python3-core \
    python3-modules \
    python3-gpiod \
"
