// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProfilingOptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class ProfilingOptions
{

    public ProfilingOptions(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public boolean notmainentry()
    {
        return PhaseOptions.getBoolean(options, "notmainentry");
    }

    private Map options;
}
