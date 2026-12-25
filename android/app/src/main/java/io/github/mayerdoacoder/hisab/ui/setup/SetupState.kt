package io.github.mayerdoacoder.hisab.ui.setup

import io.github.mayerdoacoder.hisab.ui.shop.ShopUi

internal enum class SetupStatus {
    /** This build has no way to enroll a shop. Enrollment arrives in P03. */
    UNAVAILABLE,
    READY,
    CONNECTING,
    INTERRUPTED,
}

/**
 * Gate between setup and shop screens (D-C1). Shop screens open only when [shop] is present.
 *
 * Debug and release share the enrollment gate. Only the preview supplies a fictional shop.
 */
internal class SetupState(
    val status: SetupStatus,
    val onStart: () -> Unit = {},
    val shop: ShopUi? = null,
    val notice: String? = null,
)
