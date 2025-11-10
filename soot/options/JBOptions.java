// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JBOptions.java

package soot.options;

import java.util.Map;
import soot.PhaseOptions;

public class JBOptions
{

    public JBOptions(Map options)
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

    public boolean preserve_source_annotations()
    {
        return PhaseOptions.getBoolean(options, "preserve-source-annotations");
    }

    public boolean stabilize_local_names()
    {
        return PhaseOptions.getBoolean(options, "stabilize-local-names");
    }

    public boolean model_lambdametafactory()
    {
        return PhaseOptions.getBoolean(options, "model-lambdametafactory");
    }

    private Map options;
}
