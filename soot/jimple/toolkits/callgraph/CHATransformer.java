// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CHATransformer.java

package soot.jimple.toolkits.callgraph;

import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.toolkits.pointer.DumbPointerAnalysis;
import soot.options.CHAOptions;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            CallGraphBuilder, ReachableMethods

public class CHATransformer extends SceneTransformer
{

    public CHATransformer(soot.Singletons.Global g)
    {
    }

    public static CHATransformer v()
    {
        return G.v().soot_jimple_toolkits_callgraph_CHATransformer();
    }

    protected void internalTransform(String phaseName, Map opts)
    {
        CHAOptions options = new CHAOptions(opts);
        CallGraphBuilder cg = options.apponly() ? new CallGraphBuilder() : new CallGraphBuilder(DumbPointerAnalysis.v());
        cg.build();
        if(options.verbose())
            logger.debug((new StringBuilder()).append("Number of reachable methods: ").append(Scene.v().getReachableMethods().size()).toString());
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/callgraph/CHATransformer);

}
