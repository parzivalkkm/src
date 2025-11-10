// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PurityOptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class PurityOptions
{

    public PurityOptions(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public boolean dump_summaries()
    {
        return PhaseOptions.getBoolean(options, "dump-summaries");
    }

    public boolean dump_cg()
    {
        return PhaseOptions.getBoolean(options, "dump-cg");
    }

    public boolean dump_intra()
    {
        return PhaseOptions.getBoolean(options, "dump-intra");
    }

    public boolean print()
    {
        return PhaseOptions.getBoolean(options, "print");
    }

    public boolean annotate()
    {
        return PhaseOptions.getBoolean(options, "annotate");
    }

    public boolean verbose()
    {
        return PhaseOptions.getBoolean(options, "verbose");
    }

    private Map options;
}
