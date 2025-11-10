// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldTagger.java

package soot.jimple.spark.fieldrw;

import java.util.*;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.callgraph.CallGraph;
import soot.jimple.toolkits.callgraph.TransitiveTargets;
import soot.util.HashMultiMap;

// Referenced classes of package soot.jimple.spark.fieldrw:
//            FieldReadTag, FieldWriteTag

public class FieldTagger extends BodyTransformer
{

    public FieldTagger(soot.Singletons.Global g)
    {
    }

    public static FieldTagger v()
    {
        return G.v().soot_jimple_spark_fieldrw_FieldTagger();
    }

    protected void ensureProcessed(SootMethod m)
    {
        if(processedMethods.contains(m))
            return;
        processedMethods.add(m);
        if(!m.isConcrete() || m.isPhantom())
            return;
        Iterator sIt = m.retrieveActiveBody().getUnits().iterator();
        do
        {
            if(!sIt.hasNext())
                break;
            Stmt s = (Stmt)sIt.next();
            if(s instanceof AssignStmt)
            {
                AssignStmt as = (AssignStmt)s;
                Value l = as.getLeftOp();
                if(l instanceof FieldRef)
                    methodToWrite.put(m, ((FieldRef)l).getField());
                Value r = as.getRightOp();
                if(r instanceof FieldRef)
                    methodToRead.put(m, ((FieldRef)r).getField());
            }
        } while(true);
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        int threshold = PhaseOptions.getInt(options, "threshold");
        ensureProcessed(body.getMethod());
        CallGraph cg = Scene.v().getCallGraph();
        TransitiveTargets tt = new TransitiveTargets(cg);
        Iterator sIt = body.getUnits().iterator();
label0:
        do
        {
            Stmt s;
            HashSet read;
            HashSet write;
label1:
            {
                if(!sIt.hasNext())
                    break label0;
                s = (Stmt)sIt.next();
                read = new HashSet();
                write = new HashSet();
                Iterator it = tt.iterator(s);
                do
                {
                    if(!it.hasNext())
                        break label1;
                    SootMethod target = (SootMethod)it.next();
                    ensureProcessed(target);
                    if(target.isNative() || target.isPhantom())
                        break;
                    read.addAll(methodToRead.get(target));
                    write.addAll(methodToWrite.get(target));
                } while(read.size() + write.size() <= threshold);
                continue;
            }
            s.addTag(new FieldReadTag(read));
            s.addTag(new FieldWriteTag(write));
        } while(true);
    }

    private final HashSet processedMethods = new HashSet();
    private final HashMultiMap methodToWrite = new HashMultiMap();
    private final HashMultiMap methodToRead = new HashMultiMap();
}
