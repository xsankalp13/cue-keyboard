package com.cue.android.services

import android.content.Intent
import android.inputmethodservice.InputMethodService
import android.view.View
import android.widget.FrameLayout
import android.widget.Toast
import com.cue.android.R

// This class IS the keyboard.
class CueInputMethodService : InputMethodService() {

    override fun onCreateInputView(): View {
        // 1. Inflate the visual layout we created in Step 2
        val view = layoutInflater.inflate(R.layout.view_keyboard_cue, null)

        // 2. Find the Magic Button (Lightning Bolt)
        val triggerBtn = view.findViewById<FrameLayout>(R.id.btn_cue_trigger)

        // 3. Set the Click Listener
        triggerBtn.setOnClickListener {
            // PROOF OF LIFE:
            // For today, just show a popup saying we are alive.
            // In Day 3, this will trigger the Ghost Service.
            Toast.makeText(this, "Cue AI Triggered! ⚡", Toast.LENGTH_SHORT).show()

            // TODO: Send Intent to CueRelayService
        }

        return view
    }
}