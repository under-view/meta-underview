SUMMARY = "A header only library"
DESCRIPTION = "libudo is soley a C library with functions that are commonly \
used by a variety of underview software."
HOMEPAGE = "https://github.com/under-view/libudo"
BUGTRACKER = "https://github.com/under-view/libudo/issues"
SECTION = "support"
LICENSE = "MIT"

LIC_FILES_CHKSUM = "file://LICENSE;md5=0e5b6eb08f4519838b944bb8baee0976"

SRC_URI = "git://git@github.com/under-view/${BPN};protocol=https;branch=master"
SRCREV ?= "a8b656fb56db428aaab54d117567a38a4a73ceb9"

DEPENDS = ""
RDEPENDS:${PN} = ""

inherit meson pkgconfig

# Corresponds to meson options in libcando/meson_options.txt
PACKAGECONFIG[file-ops] = "-Dfile-ops=enabled,-Dfile-ops=disabled,"
PACKAGECONFIG[jpool] = "-Djpool=enabled,-Djpool=disabled,"
PACKAGECONFIG[shm] = "-Dshm=enabled,-Dshm=disabled,"
PACKAGECONFIG[sock-tcp] = "-Dsock-tcp=enabled,-Dsock-tcp=disabled,"
PACKAGECONFIG[sock-udp] = "-Dsock-udp=enabled,-Dsock-udp=disabled,"
PACKAGECONFIG[csock-raw] = "-Dcsock-raw=enabled,-Dcsock-raw=disabled,"
PACKAGECONFIG[usock-tcp] = "-Dusock-tcp=enabled,-Dusock-tcp=disabled,"
PACKAGECONFIG[usock-udp] = "-Dusock-udp=enabled,-Dusock-udp=disabled,"
PACKAGECONFIG[vsock-tcp] = "-Dvsock-tcp=enabled,-Dvsock-tcp=disabled,"
PACKAGECONFIG[vsock-udp] = "-Dvsock-udp=enabled,-Dvsock-udp=disabled,"

PACKAGECONFIG ??= "\
    file-ops jpool shm sock-tcp sock-udp csock-raw \
    usock-tcp usock-udp vsock-tcp vsock-udp \
    "

FILE_OFFSET_BITS ?= "64"

EXTRA_OEMESON += "\
    -Dfile-offset-bits=${FILE_OFFSET_BITS} \
    --buildtype release \
    "

BBCLASSEXTEND = "nativesdk"
