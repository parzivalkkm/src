// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CPOptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class CPOptions
{

    public CPOptions(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public boolean only_regular_locals()
    {
        return PhaseOptions.getBoolean(options, "only-regular-locals");
    }

    public boolean only_stack_locals()
    {
        return PhaseOptions.getBoolean(options, "only-stack-locals");
    }

    private Map options;
}
