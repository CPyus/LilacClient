package com.lilacclient.client.gui

import net.sbo.guilib.core.dom.component
import net.sbo.guilib.core.dsl.*
import net.sbo.guilib.fabric.GuiLib

object LilacGuiScreen {

    
private val App = component("LilacClient") {
    div(className = "window") {

        // Sidebar
        div(className = "navbar") {
            h2 { +"LILAC CLIENT" }

            div(className = "nav-item active") {
                +"Utility"
            }
        }

        // Main content
        div(className = "content") {
            h2 { +"Utility" }
            p { +"Your community-driven SkyBlock toolkit." }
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
