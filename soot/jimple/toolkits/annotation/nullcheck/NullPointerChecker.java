// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullPointerChecker.java

package soot.jimple.toolkits.annotation.nullcheck;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.jimple.toolkits.annotation.tags.NullCheckTag;
import soot.options.Options;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.toolkits.scalar.FlowSet;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.annotation.nullcheck:
//            BranchedRefVarsAnalysis

public class NullPointerChecker extends BodyTransformer
{

    public NullPointerChecker(soot.Singletons.Global g)
    {
    }

    public static NullPointerChecker v()
    {
        return G.v().soot_jimple_toolkits_annotation_nullcheck_NullPointerChecker();
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        boolean isProfiling = PhaseOptions.getBoolean(options, "profiling");
        boolean enableOther = !PhaseOptions.getBoolean(options, "onlyarrayref");
        Date start = new Date();
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[npc] Null pointer check for ").append(body.getMethod().getName()).append(" started on ").append(start).toString());
        BranchedRefVarsAnalysis analysis = new BranchedRefVarsAnalysis(ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body));
        SootMethod increase = isProfiling ? Scene.v().loadClassAndSupport("MultiCounter").getMethod("void increase(int)") : null;
        Chain units = body.getUnits();
        Iterator stmtIt = units.snapshotIterator();
label0:
        do
        {
            Stmt s;
            Value obj;
label1:
            {
                if(!stmtIt.hasNext())
                    break label0;
                s = (Stmt)stmtIt.next();
                obj = null;
                if(s.containsArrayRef())
                {
                    obj = s.getArrayRef().getBase();
                    break label1;
                }
                if(!enableOther)
                    break label1;
                if(s instanceof ThrowStmt)
                {
                    obj = ((ThrowStmt)s).getOp();
                    break label1;
                }
                if(s instanceof MonitorStmt)
                {
                    obj = ((MonitorStmt)s).getOp();
                    break label1;
                }
                Iterator iterator = s.getDefBoxes().iterator();
                Value v;
                do
                {
                    if(!iterator.hasNext())
                        break;
                    ValueBox vBox = (ValueBox)iterator.next();
                    v = vBox.getValue();
                    if(v instanceof InstanceFieldRef)
                    {
                        obj = ((InstanceFieldRef)v).getBase();
                        break;
                    }
                    if(v instanceof InstanceInvokeExpr)
                    {
                        obj = ((InstanceInvokeExpr)v).getBase();
                        break;
                    }
                    if(!(v instanceof LengthExpr))
                        continue;
                    obj = ((LengthExpr)v).getOp();
                    break;
                } while(true);
                iterator = s.getUseBoxes().iterator();
                do
                {
                    if(!iterator.hasNext())
                        break label1;
                    ValueBox vBox = (ValueBox)iterator.next();
                    v = vBox.getValue();
                    if(v instanceof InstanceFieldRef)
                    {
                        obj = ((InstanceFieldRef)v).getBase();
                        break label1;
                    }
                    if(v instanceof InstanceInvokeExpr)
                    {
                        obj = ((InstanceInvokeExpr)v).getBase();
                        break label1;
                    }
                } while(!(v instanceof LengthExpr));
                obj = ((LengthExpr)v).getOp();
            }
            if(obj != null)
            {
                boolean needCheck = analysis.anyRefInfo(obj, (FlowSet)analysis.getFlowBefore(s)) != 2;
                if(isProfiling)
                {
                    int count = needCheck ? 5 : 6;
                    Jimple jimp = Jimple.v();
                    units.insertBefore(jimp.newInvokeStmt(jimp.newStaticInvokeExpr(increase.makeRef(), IntConstant.v(count))), s);
                }
                s.addTag(new NullCheckTag(needCheck));
            }
        } while(true);
        if(Options.v().verbose())
        {
            Date finish = new Date();
            long runtime = finish.getTime() - start.getTime();
            long mins = runtime / 60000L;
            long secs = (runtime % 60000L) / 1000L;
            logger.debug((new StringBuilder()).append("[npc] Null pointer checker finished. It took ").append(mins).append(" mins and ").append(secs).append(" secs.").toString());
        }
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/annotation/nullcheck/NullPointerChecker);

}
