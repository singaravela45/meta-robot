SUMMARY = "Wi-Fi configuration for wlan0 (wpa_supplicant + systemd-networkd)"
DESCRIPTION = "Installs the wpa_supplicant config and the systemd-networkd unit \
for wlan0 and enables wpa_supplicant@wlan0 at boot. SSID, key and country come \
from local.conf so no credentials are stored in the layer."
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://25-wlan.network"

S = "${UNPACKDIR}"

# Set these in conf/local.conf
#   WIFI_SSID    = "MyNetwork"
#   WIFI_PSK     = "<64 hex characters from: wpa_passphrase "MyNetwork" "password">"
#   WIFI_COUNTRY = "IN"
WIFI_SSID ?= ""
WIFI_PSK ?= ""
WIFI_COUNTRY ?= ""

RDEPENDS:${PN} = " \
    wpa-supplicant \
    iw \
    wireless-regdb-static \
    linux-firmware-rpidistro-bcm43455 \
"

inherit allarch

do_install() {
    [ -n "${WIFI_SSID}" ]    || bbfatal "robot-wifi: WIFI_SSID is not set in local.conf"
    [ -n "${WIFI_PSK}" ]     || bbfatal "robot-wifi: WIFI_PSK is not set in local.conf"
    [ -n "${WIFI_COUNTRY}" ] || bbfatal "robot-wifi: WIFI_COUNTRY is not set in local.conf"

    install -d ${D}${sysconfdir}/systemd/network
    install -m 0644 ${UNPACKDIR}/25-wlan.network ${D}${sysconfdir}/systemd/network/25-wlan.network

    install -d ${D}${sysconfdir}/wpa_supplicant
    {
        echo "ctrl_interface=/run/wpa_supplicant"
        echo "update_config=1"
        echo "country=${WIFI_COUNTRY}"
        echo ""
        echo "network={"
        echo "    ssid=\"${WIFI_SSID}\""
        echo "    psk=${WIFI_PSK}"
        echo "}"
    } > ${D}${sysconfdir}/wpa_supplicant/wpa_supplicant-wlan0.conf
    chmod 0600 ${D}${sysconfdir}/wpa_supplicant/wpa_supplicant-wlan0.conf

    # Enable wpa_supplicant@wlan0.service at boot
    install -d ${D}${sysconfdir}/systemd/system/multi-user.target.wants
    ln -sf ${systemd_system_unitdir}/wpa_supplicant@.service \
        ${D}${sysconfdir}/systemd/system/multi-user.target.wants/wpa_supplicant@wlan0.service
}

FILES:${PN} += " \
    ${sysconfdir}/systemd/network/25-wlan.network \
    ${sysconfdir}/wpa_supplicant/wpa_supplicant-wlan0.conf \
    ${sysconfdir}/systemd/system/multi-user.target.wants/wpa_supplicant@wlan0.service \
"
