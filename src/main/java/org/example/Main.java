package org.example;

import com.github.kwhat.jnativehook.GlobalScreen;
import com.github.kwhat.jnativehook.NativeHookException;
import org.example.utils.PokeCommandRunner;

import javax.swing.*;

public class Main extends JFrame {
    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "Aplicação iniciada");
        try {
            GlobalScreen.registerNativeHook();
        } catch (NativeHookException e) {
            throw new RuntimeException(e.getCause());
        }

        PokeCommandRunner pokeCommandRunner = new PokeCommandRunner();
        GlobalScreen.addNativeKeyListener(pokeCommandRunner);
    }
}