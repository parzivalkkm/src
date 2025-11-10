// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BCMOptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class BCMOptions
{

    public BCMOptions(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public boolean naive_side_effect()
    {
        return PhaseOptions.getBoolean(options, "naive-side-effect");
    }

    private Map options;
}
