// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SETOptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class SETOptions
{

    public SETOptions(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public boolean naive()
    {
        return PhaseOptions.getBoolean(options, "naive");
    }

    private Map options;
}
