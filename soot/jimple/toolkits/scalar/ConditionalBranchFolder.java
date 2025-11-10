// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConditionalBranchFolder.java

package soot.jimple.toolkits.scalar;

import java.util.Iterator;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.options.Options;
import soot.util.Chain;

// Referenced classes of package soot.jimple.toolkits.scalar:
//            Evaluator

public class ConditionalBranchFolder extends BodyTransformer
{

    public ConditionalBranchFolder(soot.Singletons.Global g)
    {
    }

    public static ConditionalBranchFolder v()
    {
        return G.v().soot_jimple_toolkits_scalar_ConditionalBranchFolder();
    }

    protected void internalTransform(Body body, String phaseName, Map options)
    {
        StmtBody stmtBody = (StmtBody)body;
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(stmtBody.getMethod().getName()).append("] Folding conditional branches...").toString());
        int numTrue = 0;
        int numFalse = 0;
        Chain units = stmtBody.getUnits();
        Iterator it = units.snapshotIterator();
        do
        {
            if(!it.hasNext())
                break;
            Unit stmt = (Unit)it.next();
            if(stmt instanceof IfStmt)
            {
                IfStmt ifs = (IfStmt)stmt;
                Value cond = Evaluator.getConstantValueOf(ifs.getCondition());
                if(cond != null)
                {
                    if(!$assertionsDisabled && !(cond instanceof IntConstant))
                        throw new AssertionError();
                    if(((IntConstant)cond).value == 1)
                    {
                        units.swapWith(stmt, Jimple.v().newGotoStmt(ifs.getTarget()));
                        numTrue++;
                    } else
                    {
                        if(!$assertionsDisabled && ((IntConstant)cond).value != 0)
                            throw new AssertionError();
                        units.remove(stmt);
                        numFalse++;
                    }
                }
            }
        } while(true);
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(stmtBody.getMethod().getName()).append("]     Folded ").append(numTrue).append(" true, ").append(numFalse).append(" conditional branches").toString());
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/scalar/ConditionalBranchFolder);
    static final boolean $assertionsDisabled = !soot/jimple/toolkits/scalar/ConditionalBranchFolder.desiredAssertionStatus();

}
