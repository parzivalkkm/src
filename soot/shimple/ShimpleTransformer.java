// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShimpleTransformer.java

package soot.shimple;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.options.Options;
import soot.util.Chain;

// Referenced classes of package soot.shimple:
//            ShimpleBody, ShimpleMethodSource, Shimple

public class ShimpleTransformer extends SceneTransformer
{

    public ShimpleTransformer(soot.Singletons.Global g)
    {
    }

    public static ShimpleTransformer v()
    {
        return G.v().soot_shimple_ShimpleTransformer();
    }

    protected void internalTransform(String phaseName, Map options)
    {
        if(Options.v().verbose())
            logger.debug("Transforming all classes in the Scene to Shimple...");
        for(Iterator iterator = Scene.v().getClasses().iterator(); iterator.hasNext();)
        {
            SootClass sClass = (SootClass)iterator.next();
            if(!sClass.isPhantom())
            {
                Iterator iterator1 = sClass.getMethods().iterator();
                while(iterator1.hasNext()) 
                {
                    SootMethod method = (SootMethod)iterator1.next();
                    if(method.isConcrete())
                        if(method.hasActiveBody())
                        {
                            Body body = method.getActiveBody();
                            ShimpleBody sBody;
                            if(body instanceof ShimpleBody)
                            {
                                sBody = (ShimpleBody)body;
                                if(!sBody.isSSA())
                                    sBody.rebuild();
                            } else
                            {
                                sBody = Shimple.v().newBody(body);
                            }
                            method.setActiveBody(sBody);
                        } else
                        {
                            method.setSource(new ShimpleMethodSource(method.getSource()));
                        }
                }
            }
        }

    }

    private static final Logger logger = LoggerFactory.getLogger(soot/shimple/ShimpleTransformer);

}
