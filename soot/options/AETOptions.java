// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   AETOptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class AETOptions
{

    public AETOptions(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public int kind()
    {
        String s = PhaseOptions.getString(options, "kind");
        if(s == null || s.isEmpty())
            return 1;
        if(s.equalsIgnoreCase("optimistic"))
            return 1;
        if(s.equalsIgnoreCase("pessimistic"))
            return 2;
        else
            throw new RuntimeException(String.format("Invalid value %s of phase option kind", new Object[] {
                s
            }));
    }

    private Map options;
    public static final int kind_optimistic = 1;
    public static final int kind_pessimistic = 2;
}
