package org.example.utils;

import com.github.kwhat.jnativehook.GlobalScreen;
import com.github.kwhat.jnativehook.NativeHookException;
import com.github.kwhat.jnativehook.keyboard.NativeKeyEvent;
import com.github.kwhat.jnativehook.keyboard.NativeKeyListener;

import javax.swing.*;
import java.awt.*;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.util.List;

public class PokeCommandRunner implements NativeKeyListener {

    private Robot robot;

    private boolean autoClicking = false;

    private Thread autoClickThread;

    private PokeChanger pokeChanger = new PokeChanger();

    private void initRobot(){
        try {
            robot = new Robot();
        } catch (AWTException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void nativeKeyPressed(NativeKeyEvent nativeEvent) {
        initRobot();
        Coordinates cord = new Coordinates();
        if (nativeEvent.getKeyCode() == NativeKeyEvent.VC_E) {
            cord = pokeChanger.selectNextPoke();
            robot.mouseMove(cord.getX(), cord.getY());
            robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
            robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
        }
        if (nativeEvent.getKeyCode() == NativeKeyEvent.VC_Q) {
            cord = pokeChanger.selectPreviousPokemon();
            robot.mouseMove(cord.getX(), cord.getY());
            robot.mousePress(InputEvent.BUTTON2_DOWN_MASK);
            robot.mouseRelease(InputEvent.BUTTON2_DOWN_MASK);
        }
        if(nativeEvent.getKeyCode() == NativeKeyEvent.VC_R){
            List<Integer> keys =
                    List.of(KeyEvent.VK_F1, KeyEvent.VK_F2, KeyEvent.VK_F3,
                            KeyEvent.VK_F4, KeyEvent.VK_F5, KeyEvent.VK_F6,
                            KeyEvent.VK_F7, KeyEvent.VK_F8, KeyEvent.VK_F9,
                            KeyEvent.VK_F10);
            for(Integer key: keys){
                robot.keyPress(key);
                robot.keyRelease(key);
            }
        }
        if(nativeEvent.getKeyCode() == NativeKeyEvent.VC_SPACE){
            robot.mouseMove(1350, 345);
            robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
            robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
        }
        if (nativeEvent.getKeyCode() == NativeKeyEvent.VC_V) {
            if(!autoClicking){
                autoClicking = true;
                robot.keyPress(KeyEvent.VK_F12);
                autoClickThread = new Thread(() -> {
                    try {
                        while (autoClicking) {
                            robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
                            robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
                            Thread.sleep(50);
                        }
                    }
                    catch (RuntimeException | InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    finally {
                        robot.keyRelease(KeyEvent.VK_F12);
                    }
                });
                autoClickThread.start();
            }
            else{
                autoClicking = false;
            }
        }
        if(nativeEvent.getKeyCode() == NativeKeyEvent.VC_DELETE){
            try{
                GlobalScreen.removeNativeKeyListener(this);
                GlobalScreen.unregisterNativeHook();
                JOptionPane.showMessageDialog(null, "Aplicação finalizada");
                System.exit(0);
            } catch (NativeHookException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
