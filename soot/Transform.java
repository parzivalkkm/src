// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Transform.java

package soot;

import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.options.Options;
import soot.util.PhaseDumper;

// Referenced classes of package soot:
//            SceneTransformer, BodyTransformer, HasPhaseOptions, PhaseOptions, 
//            Body, Transformer

public class Transform
    implements HasPhaseOptions
{

    public Transform(String phaseName, Transformer t)
    {
        DEBUG = Options.v().dump_body().contains(phaseName);
        this.phaseName = phaseName;
        this.t = t;
    }

    public String getPhaseName()
    {
        return phaseName;
    }

    public Transformer getTransformer()
    {
        return t;
    }

    public String getDeclaredOptions()
    {
        if(declaredOpts != null)
            return declaredOpts;
        else
            return Options.getDeclaredOptionsForPhase(phaseName);
    }

    public String getDefaultOptions()
    {
        if(defaultOpts != null)
            return defaultOpts;
        else
            return Options.getDefaultOptionsForPhase(phaseName);
    }

    public void setDeclaredOptions(String options)
    {
        declaredOpts = options;
    }

    public void setDefaultOptions(String options)
    {
        defaultOpts = options;
    }

    public void apply()
    {
        Map options = PhaseOptions.v().getPhaseOptions(phaseName);
        if(PhaseOptions.getBoolean(options, "enabled") && Options.v().verbose())
            logger.debug((new StringBuilder()).append("Applying phase ").append(phaseName).append(" to the scene.").toString());
        if(DEBUG)
            PhaseDumper.v().dumpBefore(getPhaseName());
        ((SceneTransformer)t).transform(phaseName, options);
        if(DEBUG)
            PhaseDumper.v().dumpAfter(getPhaseName());
    }

    public void apply(Body b)
    {
        if(b == null)
            return;
        Map options = PhaseOptions.v().getPhaseOptions(phaseName);
        if(PhaseOptions.getBoolean(options, "enabled") && Options.v().verbose())
            logger.debug((new StringBuilder()).append("Applying phase ").append(phaseName).append(" to ").append(b.getMethod()).append(".").toString());
        if(DEBUG)
            PhaseDumper.v().dumpBefore(b, getPhaseName());
        ((BodyTransformer)t).transform(b, phaseName, options);
        if(DEBUG)
            PhaseDumper.v().dumpAfter(b, getPhaseName());
    }

    public String toString()
    {
        return phaseName;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/Transform);
    private final boolean DEBUG;
    private String declaredOpts;
    private String defaultOpts;
    final String phaseName;
    final Transformer t;

}
