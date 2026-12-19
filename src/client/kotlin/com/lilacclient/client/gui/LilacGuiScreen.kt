package com.lilacclient.client.gui

import net.sbo.guilib.core.dom.component
import net.sbo.guilib.core.dsl.*
import net.sbo.guilib.fabric.GuiLib
import com.lilacclient.client.features.FeatureSettings

object LilacGuiScreen {

    private enum class page {
        HOME,
        HUD_EDITOR,
        MISC,
        QOL
    }

    private fun NodeBuilder.renderPage(
        selectedPage: page,
        swapperFOV: Boolean,
        setSwapperFOV: (Boolean) -> Unit,
        keystrokesDisplay: Boolean,
        setKeystrokesDisplay: (Boolean) -> Unit,
        disableFireOverlay: Boolean,
        setDisableFireOverlay: (Boolean) -> Unit
    ) {
        when (selectedPage) {
            page.HOME -> {
                scroll {
                    h1 { +"Thank you for supporting Lilac Client!" }

                    h2 { +"Client Info" }
                    p { +"Version 0.1.0" }
                    p { +"Latest update: Initial Development Release" }

                    h2 { +"Latest Changelog" }
                    p { +"- Initial GUI Implementation" }
                    p { +"- Added Sidebar Navigation" }
                    p { +"- Created Features Category" }

                    h2 { +"Credits" }
                    p { +"Developer: Pyus" }
                    p { +"GUI Library: SBO GuiLib" }
                }
            }

            page.HUD_EDITOR -> {
                h2 { +"HUD Editor & Features" }
                p { +"Edit your HUD elements and customize their appearance." }

                div(
                    className = if (keystrokesDisplay) "feature-toggle enabled" else "feature-toggle",
                    onClick = { setKeystrokesDisplay(!keystrokesDisplay) }
                ) {
                    div(className = "feature-info") {
                        p(className = "feature-name") {
                            +"Keystrokes Display"
                        }

                        p(className = "feature-description") {
                            +"Show your WASD, SPACE, LMB, and RMB inputs on screen."
                        }
                    }

                    p(className = "feature-status") {
                        +if (keystrokesDisplay) "ON" else "OFF"
                    }
                }
            }

            page.MISC -> {
                h2 { +"Miscellaneous" }
                p { +"Various utility features for your SkyBlock experience." }

                div(
                    className = if (swapperFOV) "feature-toggle enabled" else "feature-toggle",
                    onClick = { setSwapperFOV(!swapperFOV) }
                ) {
                    div(className = "feature-info") {
                        p(className = "feature-name") {
                            +"FOV Swapper"
                        }

                        p(className = "feature-description") {
                            +"Toggle the FOV swapper feature on and off. Suggested by @lunatyrain"
                        }
                    }

                    p(className = "feature-status") {
                        +if (swapperFOV) "ON" else "OFF"
                    }
                }
            }

            page.QOL -> {
                h2 { +"Quality of Life Features" }
                p { +"Enhance your gameplay with these convenient features." }

                div(
                    className = if (disableFireOverlay) "feature-toggle enabled" else "feature-toggle",
                    onClick = { setDisableFireOverlay(!disableFireOverlay) }
                ) {
                    div(className = "feature-info") {
                        p(className = "feature-name") {
                            +"Disable Fire Overlay"
                        }

                        p(className = "feature-description") {
                            +"Toggle the fire overlay on and off for a clearer view. Suggested by @TheLunarSamurai_1"
                        }
                    }

                    p(className = "feature-status") {
                        +if (disableFireOverlay) "ON" else "OFF"
                    }
                }
            }
        }
    }

    private val App = component("LilacClient") {
        var currentPage by useState(page.HOME)

        var disableFireOverlay by useState(FeatureSettings.disableFireOverlay)
        var swapperFOV by useState(FeatureSettings.swapperFOV)
        var keystrokesDisplay by useState(FeatureSettings.keystrokesDisplay)

        div(className = "window") {

            // Sidebar
            div(className = "navbar") {
                h2 { +"LILAC CLIENT" }

                div(
                    className = if (currentPage == page.HOME) "nav-item selected" else "nav-item",
                    onClick = { currentPage = page.HOME }
                ) {
                    +"Home"
                }

                div(
                    className = if (currentPage == page.HUD_EDITOR) "nav-item selected" else "nav-item",
                    onClick = { currentPage = page.HUD_EDITOR }
                ) {
                    +"HUD Editor & Features"
                }

                div(
                    className = if (currentPage == page.MISC) "nav-item selected" else "nav-item",
                    onClick = { currentPage = page.MISC }
                ) {
                    +"Misc."
                }

                div(
                    className = if (currentPage == page.QOL) "nav-item selected" else "nav-item",
                    onClick = { currentPage = page.QOL }
                ) {
                    +"QOL Features"
                }
            }

            // Main content
            div(className = "content") {
                renderPage(
                    currentPage,
                    swapperFOV,
                    {
                        swapperFOV = it
                        FeatureSettings.swapperFOV = it
                    },
                    keystrokesDisplay,
                    {
                        keystrokesDisplay = it
                        FeatureSettings.keystrokesDisplay = it
                    },
                    disableFireOverlay,
                    {
                        disableFireOverlay = it
                        FeatureSettings.disableFireOverlay = it
                    }
                )
            }
        }
    }

    @JvmStatic
    fun open() {
        GuiLib.open(
            App,
            stylesheets = listOf("lilacclient:ui/main.css"),
            title = "Lilac Client",
            pauseGame = false
        )
    }
}