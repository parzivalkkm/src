// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RenameDuplicatedClasses.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class RenameDuplicatedClasses
{

    public RenameDuplicatedClasses(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public String fixed_class_names()
    {
        return PhaseOptions.getString(options, "fcn fixed-class-names");
    }

    private Map options;
}
