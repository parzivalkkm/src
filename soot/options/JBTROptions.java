// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JBTROptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class JBTROptions
{

    public JBTROptions(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public boolean use_older_type_assigner()
    {
        return PhaseOptions.getBoolean(options, "use-older-type-assigner");
    }

    public boolean compare_type_assigners()
    {
        return PhaseOptions.getBoolean(options, "compare-type-assigners");
    }

    public boolean ignore_nullpointer_dereferences()
    {
        return PhaseOptions.getBoolean(options, "ignore-nullpointer-dereferences");
    }

    private Map options;
}
