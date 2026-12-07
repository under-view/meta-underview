SUMMARY = "Adds any scripts that may need to be sourced \
for target environment when sourcing sdk environment script."

DESCRIPTION = "${SUMMARY}"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${UNDERVIEW_LAYERDIR}/LICENSE;md5=70b70ccf49847e3d231adfdce462db32"

SRC_URI = "\
    file://additional-vars.sh \
    file://graphics.sh \
    "

PV = "1.0"
PR = "r0"

EXCLUDE_FROM_WORLD = "1"

S = "${UNPACKDIR}"

inherit linuxloader nativesdk

do_install() {
    local env_setup_d="${D}/${SDKPATHNATIVE}/environment-setup.d/${TARGET_ARCH}"

    install -d ${env_setup_d}

    install -m 0644 ${S}/additional-vars.sh ${env_setup_d}
    install -m 0644 ${S}/graphics.sh ${env_setup_d}

    sed -i ${env_setup_d}/additional-vars.sh \
        -e "s,@LIBDIR@,${libdir},g" \
        -e "s,@DATADIR@,${datadir},g" \
        -e "s,@LD_LOADER@,${@get_linuxloader(d)},g"

    sed -i ${env_setup_d}/graphics.sh \
        -e "s,@LIBDIR@,${libdir},g" \
        -e "s,@DATADIR@,${datadir},g"
}

PACKAGES = "${PN}"
FILES:${PN} = "${SDKPATHNATIVE}/environment-setup.d/${TARGET_ARCH}"
