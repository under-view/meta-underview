SUMMARY = "Underview development SDK"
LICENSE = "MIT"

inherit populate_sdk

SDK_TITLE = "Underview SDK"
SDK_VERSION = "${@d.getVar('DISTRO_VERSION').replace('snapshot-${DATE}', 'snapshot')}"
SDK_VERSION[vardepsexclude] = "DATE"
SDK_NAME_PREFIX = "underview"
SDK_NAME = "${SDK_ARCH}-${TUNE_PKGARCH}-${SDK_NAME_PREFIX}"
TOOLCHAIN_OUTPUTNAME = "${SDK_NAME}-${SDK_VERSION}"

##############################################
# Tools needed to cross-compile applications #
##############################################

HOST_BUILD_TOOLS = "\
    nativesdk-make \
    nativesdk-ninja \
    nativesdk-meson \
    "

HOST_GRAPHICS_TOOLS = "\
    nativesdk-glslang \
    nativesdk-wayland-tools \
    "

HOST_DOC_TOOLS = "\
    nativesdk-python3-sphinx \
    nativesdk-python3-sphinx-rtd-theme \
    nativesdk-python3-breathe \
    nativesdk-python3-pytest \
    nativesdk-doxygen \
    "

TOOLCHAIN_HOST_TASK += "\
    nativesdk-target-env \
    ${HOST_BUILD_TOOLS} \
    ${HOST_GRAPHICS_TOOLS} \
    ${HOST_DOC_TOOLS} \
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
