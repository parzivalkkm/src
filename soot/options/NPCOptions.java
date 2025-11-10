// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NPCOptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class NPCOptions
{

    public NPCOptions(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public boolean only_array_ref()
    {
        return PhaseOptions.getBoolean(options, "only-array-ref");
    }

    public boolean profiling()
    {
        return PhaseOptions.getBoolean(options, "profiling");
    }

    private Map options;
}
