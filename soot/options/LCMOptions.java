// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LCMOptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class LCMOptions
{

    public LCMOptions(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public boolean unroll()
    {
        return PhaseOptions.getBoolean(options, "unroll");
    }

    public boolean naive_side_effect()
    {
        return PhaseOptions.getBoolean(options, "naive-side-effect");
    }

    public int safety()
    {
        String s = PhaseOptions.getString(options, "safety");
        if(s == null || s.isEmpty())
            return 1;
        if(s.equalsIgnoreCase("safe"))
            return 1;
        if(s.equalsIgnoreCase("medium"))
            return 2;
        if(s.equalsIgnoreCase("unsafe"))
            return 3;
        else
            throw new RuntimeException(String.format("Invalid value %s of phase option safety", new Object[] {
                s
            }));
    }

    private Map options;
    public static final int safety_safe = 1;
    public static final int safety_medium = 2;
    public static final int safety_unsafe = 3;
}
