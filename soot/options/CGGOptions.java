// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CGGOptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class CGGOptions
{

    public CGGOptions(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public boolean show_lib_meths()
    {
        return PhaseOptions.getBoolean(options, "show-lib-meths");
    }

    private Map options;
}
