package de.minhperry.fixaltgr;

import com.github.kwhat.jnativehook.keyboard.NativeKeyEvent;
import com.github.kwhat.jnativehook.keyboard.NativeKeyListener;

public class GlobalKeyboardListener implements NativeKeyListener {
	public boolean altPressed = false;
	public boolean ctrlPressed = false;

	public void nativeKeyPressed(NativeKeyEvent ev) {
		if (ev.getKeyCode() == NativeKeyEvent.VC_ALT) {
			altPressed = true;
		}
		if (ev.getKeyCode() == NativeKeyEvent.VC_CONTROL) {
			ctrlPressed = true;
		}
	}

	public void nativeKeyReleased(NativeKeyEvent ev) {
		if (ev.getKeyCode() == NativeKeyEvent.VC_ALT) {
			altPressed = false;
		}
		if (ev.getKeyCode() == NativeKeyEvent.VC_CONTROL) {
			ctrlPressed = false;
		}
	}
}
