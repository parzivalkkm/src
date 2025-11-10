// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CallGraphPack.java

package soot.jimple.toolkits.callgraph;

import java.util.*;
import soot.*;
import soot.options.CGOptions;

// Referenced classes of package soot.jimple.toolkits.callgraph:
//            ClinitElimTransformer

public class CallGraphPack extends RadioScenePack
{

    public CallGraphPack(String name)
    {
        super(name);
    }

    protected void internalApply()
    {
        CGOptions options = new CGOptions(PhaseOptions.v().getPhaseOptions(this));
        if(!Scene.v().hasCustomEntryPoints())
        {
            if(!options.implicit_entry())
                Scene.v().setEntryPoints(EntryPoints.v().application());
            if(options.all_reachable())
            {
                List entryPoints = new ArrayList();
                entryPoints.addAll(EntryPoints.v().all());
                entryPoints.addAll(EntryPoints.v().methodsOfApplicationClasses());
                Scene.v().setEntryPoints(entryPoints);
            }
        }
        super.internalApply();
        if(options.trim_clinit())
        {
            ClinitElimTransformer trimmer = new ClinitElimTransformer();
            for(Iterator iterator = Scene.v().getClasses(3).iterator(); iterator.hasNext();)
            {
                SootClass cl = (SootClass)iterator.next();
                Iterator iterator1 = cl.getMethods().iterator();
                while(iterator1.hasNext()) 
                {
                    SootMethod m = (SootMethod)iterator1.next();
                    if(m.isConcrete() && m.hasActiveBody())
                        trimmer.transform(m.getActiveBody());
                }
            }

        }
    }
}
