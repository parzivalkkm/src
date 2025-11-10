// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LineNumberAdder.java

package soot.jimple.toolkits.annotation;

import java.util.*;
import soot.*;
import soot.jimple.IdentityStmt;
import soot.tagkit.LineNumberTag;
import soot.util.Chain;

public class LineNumberAdder extends SceneTransformer
{

    public LineNumberAdder(soot.Singletons.Global g)
    {
    }

    public static LineNumberAdder v()
    {
        return G.v().soot_jimple_toolkits_annotation_LineNumberAdder();
    }

    public void internalTransform(String phaseName, Map opts)
    {
        for(Iterator it = Scene.v().getApplicationClasses().snapshotIterator(); it.hasNext();)
        {
            SootClass sc = (SootClass)it.next();
            HashMap lineToMeth = new HashMap();
            Iterator iterator = (new ArrayList(sc.getMethods())).iterator();
            do
            {
                if(!iterator.hasNext())
                    break;
                SootMethod meth = (SootMethod)iterator.next();
                if(meth.isConcrete())
                {
                    Chain units = meth.retrieveActiveBody().getUnits();
                    Unit s;
                    for(s = (Unit)units.getFirst(); s instanceof IdentityStmt; s = (Unit)units.getSuccOf(s));
                    LineNumberTag tag = (LineNumberTag)s.getTag("LineNumberTag");
                    if(tag != null)
                        lineToMeth.put(Integer.valueOf(tag.getLineNumber()), meth);
                }
            } while(true);
            iterator = sc.getMethods().iterator();
            while(iterator.hasNext()) 
            {
                SootMethod meth = (SootMethod)iterator.next();
                if(meth.isConcrete())
                {
                    Chain units = meth.retrieveActiveBody().getUnits();
                    Unit s;
                    for(s = (Unit)units.getFirst(); s instanceof IdentityStmt; s = (Unit)units.getSuccOf(s));
                    LineNumberTag tag = (LineNumberTag)s.getTag("LineNumberTag");
                    if(tag != null)
                    {
                        int line_num = tag.getLineNumber() - 1;
                        if(lineToMeth.containsKey(Integer.valueOf(line_num)))
                            meth.addTag(new LineNumberTag(line_num + 1));
                        else
                            meth.addTag(new LineNumberTag(line_num));
                    }
                }
            }
        }

    }
}
