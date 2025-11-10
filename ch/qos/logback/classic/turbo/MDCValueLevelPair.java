// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MDCValueLevelPair.java

package ch.qos.logback.classic.turbo;

import ch.qos.logback.classic.Level;

public class MDCValueLevelPair
{

    public MDCValueLevelPair()
    {
    }

    public String getValue()
    {
        return value;
    }

    public void setValue(String name)
    {
        value = name;
    }

    public Level getLevel()
    {
        return level;
    }

    public void setLevel(Level level)
    {
        this.level = level;
    }

    private String value;
    private Level level;
}
