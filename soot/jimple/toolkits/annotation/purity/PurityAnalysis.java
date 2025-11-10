// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PurityAnalysis.java

package soot.jimple.toolkits.annotation.purity;

import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.PurityOptions;

// Referenced classes of package soot.jimple.toolkits.annotation.purity:
//            PurityInterproceduralAnalysis

public class PurityAnalysis extends SceneTransformer
{

    public PurityAnalysis(soot.Singletons.Global g)
    {
    }

    public static PurityAnalysis v()
    {
        return G.v().soot_jimple_toolkits_annotation_purity_PurityAnalysis();
    }

    protected void internalTransform(String phaseName, Map options)
    {
        PurityOptions opts = new PurityOptions(options);
        logger.debug("[AM] Analysing purity");
        Scene sc = Scene.v();
        new PurityInterproceduralAnalysis(sc.getCallGraph(), sc.getEntryPoints().iterator(), opts);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/annotation/purity/PurityAnalysis);

}
