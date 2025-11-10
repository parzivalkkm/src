// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShimpleOptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class ShimpleOptions
{

    public ShimpleOptions(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public boolean node_elim_opt()
    {
        return PhaseOptions.getBoolean(options, "node-elim-opt");
    }

    public boolean standard_local_names()
    {
        return PhaseOptions.getBoolean(options, "standard-local-names");
    }

    public boolean extended()
    {
        return PhaseOptions.getBoolean(options, "extended");
    }

    public boolean debug()
    {
        return PhaseOptions.getBoolean(options, "debug");
    }

    private Map options;
}
