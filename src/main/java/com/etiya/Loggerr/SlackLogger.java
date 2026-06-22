package com.etiya.Loggerr;

public class SlackLogger extends Logger {
    public void log(String level, String msg){
        System.out.println("[SLACK]");
    }
}
