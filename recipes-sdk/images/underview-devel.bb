SUMMARY = "Underview development SDK"
LICENSE = "MIT"

inherit populate_sdk

SDK_NAME_PREFIX = ""
SDK_VERSION = "${DISTRO_VERSION}"
SDK_NAME = "${SDK_ARCH}-${TUNE_PKGARCH}-${MACHINE}"
TOOLCHAIN_OUTPUTNAME = "${SDK_NAME}-${SDK_VERSION}"

##############################################
# Tools needed to cross-compile applications #
##############################################
HOST_BUILD_ESSENTIALS = "\
    nativesdk-make \
    nativesdk-ninja \
    nativesdk-meson \
    "

HOST_GRAPHICS_DEPENDS = "\
    nativesdk-glslang \
    nativesdk-wayland-tools \
    "

TOOLCHAIN_HOST_TASK += "\
    ${HOST_GRAPHICS_DEPENDS} \
    ${HOST_BUILD_ESSENTIALS} \
    "

####################################
# Target dependencies for building #
####################################

TESTING_DEPENDS = "\
    cmocka \
    gdbserver \
    "

GRAPHICS_DEPENDS = "\
    vulkan-tools \
    vulkan-loader \
    vulkan-headers \
    vulkan-validation-layers \
    glslang \
    cglm \
    libdrm \
    libgbm \
    systemd \
    udev \
    seatd \
    libinput \
    wayland \
    wayland-protocols \
    shaderc \
    libxcb \
    xcb-util-wm \
    glfw \
    libsdl2 \
    ${@bb.utils.contains('DISTRO_FEATURES', 'opengl', 'libglu glew', '', d)} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'glvnd', 'libglvnd', '', d)} \
    "

UPROVISION_DEPENDS = "\
    libudo \
    util-linux-fdisk \
    "

IMAGE_INSTALL = "\
    ${TESTING_DEPENDS} \
    ${GRAPHICS_DEPENDS} \
    ${UPROVISION_DEPENDS} \
    ${LIBC_DEPENDENCIES} \
    "

TOOLCHAIN_TARGET_TASK += "${IMAGE_INSTALL}"
