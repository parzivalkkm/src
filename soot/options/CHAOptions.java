// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CHAOptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class CHAOptions
{

    public CHAOptions(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public boolean verbose()
    {
        return PhaseOptions.getBoolean(options, "verbose");
    }

    public boolean apponly()
    {
        return PhaseOptions.getBoolean(options, "apponly");
    }

    private Map options;
}
