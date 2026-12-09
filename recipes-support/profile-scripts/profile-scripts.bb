SUMMARY = "Scripts to source upon login \
to get a better development environment."

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${UNDERVIEW_LAYERDIR}/LICENSE;md5=70b70ccf49847e3d231adfdce462db32"

FILESEXTRAPATHS:prepend := "${THISDIR}/scripts:"

SRC_URI = "\
    file://extra-alias.sh \
    file://extra-env-vars.sh \
    file://screen-resize.sh \
    file://set-bash-prompt.sh \
    "

S = "${UNPACKDIR}"

do_install() {
    install -d "${D}${sysconfdir}/profile.d"

    install -m 0444 "${S}/extra-alias.sh" "${D}${sysconfdir}/profile.d"
    install -m 0444 "${S}/extra-env-vars.sh" "${D}${sysconfdir}/profile.d"
    install -m 0444 "${S}/set-bash-prompt.sh" "${D}${sysconfdir}/profile.d"
    install -m 0444 "${S}/screen-resize.sh" "${D}${sysconfdir}/profile.d"
}

FILES:${PN} += "${sysconfdir}/profile.d"
