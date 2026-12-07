SUMMARY = "Short for uprovision."
DESCRIPTION = "It's a disk manipulation wrapper library \
and application. Used by underview to resize partitions."
HOMEPAGE = "https://github.com/under-view/uprov"
BUGTRACKER = "https://github.com/under-view/uprov/issues"
SECTION = "support"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://LICENSE;md5=76885e6f5adb980752d2ac5ea418fcf8"

SRC_URI = "git://git@github.com/under-view/${BPN};protocol=https;branch=master"
SRCREV ?= "2cded8f4e44659a65462a059fa66c082df1ce633"

DEPENDS = "libudo util-linux"
RDEPENDS:${PN} = "libudo util-linux"

PACKAGECONFIG ??= ""

inherit meson pkgconfig

EXTRA_OEMESON += "--buildtype release"

BBCLASSEXTEND = "nativesdk"
