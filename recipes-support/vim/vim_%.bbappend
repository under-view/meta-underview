FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI:append = "\
    file://vimrc \
    "

do_install:append() {
    install -m 0644 ${UNPACKDIR}/vimrc ${D}/${datadir}/${BPN}/vimrc
}

