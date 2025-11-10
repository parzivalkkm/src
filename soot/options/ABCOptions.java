// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ABCOptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class ABCOptions
{

    public ABCOptions(Map options)
    {
        this.options = options;
    }

    public boolean enabled()
    {
        return PhaseOptions.getBoolean(options, "enabled");
    }

    public boolean with_all()
    {
        return PhaseOptions.getBoolean(options, "with-all");
    }

    public boolean with_cse()
    {
        return PhaseOptions.getBoolean(options, "with-cse");
    }

    public boolean with_arrayref()
    {
        return PhaseOptions.getBoolean(options, "with-arrayref");
    }

    public boolean with_fieldref()
    {
        return PhaseOptions.getBoolean(options, "with-fieldref");
    }

    public boolean with_classfield()
    {
        return PhaseOptions.getBoolean(options, "with-classfield");
    }

    public boolean with_rectarray()
    {
        return PhaseOptions.getBoolean(options, "with-rectarray");
    }

    public boolean profiling()
    {
        return PhaseOptions.getBoolean(options, "profiling");
    }

    public boolean add_color_tags()
    {
        return PhaseOptions.getBoolean(options, "add-color-tags");
    }

    private Map options;
}
