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
INHIBIT_DEFAULT_DEPS = "1"

S = "${UNPACKDIR}"

inherit linuxloader nativesdk

do_install() {
    local sdk_libdir="/usr/${BASE_LIB:tune-${DEFAULTTUNE}}"
    local sdk_datadir="$(echo ${datadir} | sed 's#${base_prefix}##')"
    local env_setup_d="${D}/${SDKPATHNATIVE}/environment-setup.d/${TARGET_ARCH}"
    local sdk_ld_loader="$(echo ${@get_linuxloader(d)} | sed 's#${base_libdir}##')"

    install -d ${env_setup_d}

    install -m 0644 ${S}/additional-vars.sh ${env_setup_d}
    install -m 0644 ${S}/graphics.sh ${env_setup_d}

    sed -i ${env_setup_d}/additional-vars.sh \
        -e "s,@LIBDIR@,${sdk_libdir},g" \
        -e "s,@DATADIR@,${sdk_datadir},g" \
        -e "s,@LD_LOADER@,${sdk_ld_loader},g"

    sed -i ${env_setup_d}/graphics.sh \
        -e "s,@LIBDIR@,${sdk_libdir},g" \
        -e "s,@DATADIR@,${sdk_datadir},g"
}

PACKAGES = "${PN}"
FILES:${PN} = "${SDKPATHNATIVE}/environment-setup.d/${TARGET_ARCH}"
