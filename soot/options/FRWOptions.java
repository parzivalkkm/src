// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FRWOptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class FRWOptions
{

    public FRWOptions(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public int threshold()
    {
        return PhaseOptions.getInt(options, "threshold");
    }

    private Map options;
}
