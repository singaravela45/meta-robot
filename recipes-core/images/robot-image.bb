SUMMARY = "Robot image: Wi-Fi, motor controller and web control page"
LICENSE = "MIT"

inherit core-image

IMAGE_INSTALL:append = " \
    robot-wifi \
    robot-controller \
    robot-web \
    kernel-modules \
    iproute2 \
    iputils-ping \
"