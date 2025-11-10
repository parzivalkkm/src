// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JJOptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class JJOptions
{

    public JJOptions(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public boolean use_original_names()
    {
        return PhaseOptions.getBoolean(options, "use-original-names");
    }

    private Map options;
}
