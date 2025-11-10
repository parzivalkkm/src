// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnreachableMethodsTagger.java

package soot.jimple.toolkits.annotation.methods;

import java.util.*;
import soot.*;
import soot.jimple.toolkits.callgraph.ReachableMethods;
import soot.tagkit.ColorTag;
import soot.tagkit.StringTag;
import soot.util.Chain;

public class UnreachableMethodsTagger extends SceneTransformer
{

    public UnreachableMethodsTagger(soot.Singletons.Global g)
    {
    }

    public static UnreachableMethodsTagger v()
    {
        return G.v().soot_jimple_toolkits_annotation_methods_UnreachableMethodsTagger();
    }

    protected void internalTransform(String phaseName, Map options)
    {
        ArrayList methodList = new ArrayList();
        for(Iterator getClassesIt = Scene.v().getApplicationClasses().iterator(); getClassesIt.hasNext();)
        {
            SootClass appClass = (SootClass)getClassesIt.next();
            Iterator getMethodsIt = appClass.getMethods().iterator();
            while(getMethodsIt.hasNext()) 
            {
                SootMethod method = (SootMethod)getMethodsIt.next();
                if(!Scene.v().getReachableMethods().contains(method))
                    methodList.add(method);
            }
        }

        SootMethod unusedMethod;
        for(Iterator unusedIt = methodList.iterator(); unusedIt.hasNext(); unusedMethod.addTag(new ColorTag(255, 0, 0, true, "Unreachable Methods")))
        {
            unusedMethod = (SootMethod)unusedIt.next();
            unusedMethod.addTag(new StringTag((new StringBuilder()).append("Method ").append(unusedMethod.getName()).append(" is not reachable!").toString(), "Unreachable Methods"));
        }

    }
}
