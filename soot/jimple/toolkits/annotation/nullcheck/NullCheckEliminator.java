// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullCheckEliminator.java

package soot.jimple.toolkits.annotation.nullcheck;

import java.util.Map;
import soot.*;
import soot.jimple.*;
import soot.toolkits.graph.ExceptionalUnitGraphFactory;
import soot.toolkits.graph.UnitGraph;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.annotation.nullcheck:
//            NullnessAnalysis

public class NullCheckEliminator extends BodyTransformer
{
    public static class AnalysisFactory
    {

        public NullnessAnalysis newAnalysis(UnitGraph g)
        {
            return new NullnessAnalysis(g);
        }

        public AnalysisFactory()
        {
        }
    }


    public NullCheckEliminator()
    {
        this(new AnalysisFactory());
    }

    public NullCheckEliminator(AnalysisFactory f)
    {
        analysisFactory = f;
    }

    public void internalTransform(Body body, String phaseName, Map options)
    {
        boolean changed;
        do
        {
            changed = false;
            NullnessAnalysis analysis = analysisFactory.newAnalysis(ExceptionalUnitGraphFactory.createExceptionalUnitGraph(body));
            Chain units = body.getUnits();
            Unit u = (Unit)units.getFirst();
label0:
            do
            {
label1:
                {
                    if(u == null)
                        break label0;
                    if(!(u instanceof IfStmt))
                        break label1;
                    IfStmt is = (IfStmt)u;
                    Value c = is.getCondition();
                    if(!(c instanceof EqExpr) && !(c instanceof NeExpr))
                        break label1;
                    BinopExpr e = (BinopExpr)c;
                    Immediate i;
                    if(e.getOp2() instanceof NullConstant)
                        i = (Immediate)e.getOp1();
                    else
                    if(e.getOp1() instanceof NullConstant)
                        i = (Immediate)e.getOp2();
                    else
                        i = null;
                    if(i == null)
                        break label1;
                    int elim = 0;
                    if(analysis.isAlwaysNonNullBefore(u, i))
                        elim = (c instanceof EqExpr) ? -1 : 1;
                    if(analysis.isAlwaysNullBefore(u, i))
                        elim = (c instanceof EqExpr) ? 1 : -1;
                    Stmt newstmt;
                    switch(elim)
                    {
                    default:
                        break label1;

                    case -1: 
                        newstmt = Jimple.v().newNopStmt();
                        break;

                    case 1: // '\001'
                        newstmt = Jimple.v().newGotoStmt(is.getTarget());
                        break;
                    }
                    if(!$assertionsDisabled && newstmt == null)
                        throw new AssertionError();
                    units.swapWith(u, newstmt);
                    u = newstmt;
                    changed = true;
                }
                u = (Unit)units.getSuccOf(u);
            } while(true);
        } while(changed);
    }

    private AnalysisFactory analysisFactory;
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/annotation/nullcheck/NullCheckEliminator.desiredAssertionStatus();

}
