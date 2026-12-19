SUMMARY = "Robot web control page"
DESCRIPTION = "Web application from the drivebot-app repository. Serves the control \
page on port 8080 and forwards commands to robot-controller."
HOMEPAGE = "https://github.com/singaravela45/drivebot-app"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=42d8c331b2b3ab473ff75b991a6b55e4"

SRC_URI = " \
    git://github.com/singaravela45/drivebot-app.git;protocol=https;branch=main \
    file://robot-web.service \
"
SRCREV = "261497681189759b8e8316c177a018715cc59ec8"
PV = "1.0+git"

S = "${UNPACKDIR}/${BP}"

inherit systemd

SYSTEMD_SERVICE:${PN} = "robot-web.service"
SYSTEMD_AUTO_ENABLE = "enable"

do_install() {
    # app.py looks for static/ next to itself
    install -d ${D}${datadir}/robot-web/static
    install -m 0755 ${S}/web/app.py ${D}${datadir}/robot-web/app.py
    install -m 0644 ${S}/web/static/index.html ${D}${datadir}/robot-web/static/index.html

    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${UNPACKDIR}/robot-web.service ${D}${systemd_system_unitdir}/robot-web.service
}

FILES:${PN} += " \
    ${datadir}/robot-web \
    ${systemd_system_unitdir}/robot-web.service \
"

# Talks to robot-controller over HTTP, so no build-time link; recommend it
RDEPENDS:${PN} = "python3-core python3-modules"
RRECOMMENDS:${PN} = "robot-controller"
