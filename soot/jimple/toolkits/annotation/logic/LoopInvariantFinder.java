// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LoopInvariantFinder.java

package soot.jimple.toolkits.annotation.logic;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.tagkit.ColorTag;
import soot.tagkit.LoopInvariantTag;
import soot.toolkits.graph.UnitGraph;
import soot.toolkits.scalar.SmartLocalDefs;
import soot.toolkits.scalar.SmartLocalDefsPool;

// Referenced classes of package soot.jimple.toolkits.annotation.logic:
//            LoopFinder, Loop

public class LoopInvariantFinder extends BodyTransformer
{

    public LoopInvariantFinder(soot.Singletons.Global g)
    {
    }

    public static LoopInvariantFinder v()
    {
        return G.v().soot_jimple_toolkits_annotation_logic_LoopInvariantFinder();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        SmartLocalDefs sld = SmartLocalDefsPool.v().getSmartLocalDefsFor(b);
        UnitGraph g = sld.getGraph();
        NaiveSideEffectTester nset = new NaiveSideEffectTester();
        Collection loops = (new LoopFinder()).getLoops(b);
        constants = new ArrayList();
        if(loops.isEmpty())
            return;
        for(Iterator lIt = loops.iterator(); lIt.hasNext();)
        {
            Loop loop = (Loop)lIt.next();
            Stmt header = loop.getHead();
            Collection loopStmts = loop.getLoopStatements();
            Iterator bIt = loopStmts.iterator();
            while(bIt.hasNext()) 
            {
                Stmt tStmt = (Stmt)bIt.next();
                handleLoopBodyStmt(tStmt, nset, loopStmts);
            }
        }

    }

    private void handleLoopBodyStmt(Stmt s, NaiveSideEffectTester nset, Collection loopStmts)
    {
        Iterator useBoxesIt;
        boolean result;
        if(s instanceof DefinitionStmt)
        {
            DefinitionStmt ds = (DefinitionStmt)s;
            if((ds.getLeftOp() instanceof Local) && (ds.getRightOp() instanceof Constant))
                if(!constants.contains(ds.getLeftOp()))
                    constants.add(ds.getLeftOp());
                else
                    constants.remove(ds.getLeftOp());
        }
        if((s instanceof GotoStmt) || (s instanceof InvokeStmt))
            return;
        logger.debug((new StringBuilder()).append("s : ").append(s).append(" use boxes: ").append(s.getUseBoxes()).append(" def boxes: ").append(s.getDefBoxes()).toString());
        useBoxesIt = s.getUseBoxes().iterator();
        result = true;
_L2:
        Value v;
        Iterator loopStmtsIt;
        do
        {
            if(!useBoxesIt.hasNext())
                break MISSING_BLOCK_LABEL_396;
            ValueBox vb = (ValueBox)useBoxesIt.next();
            v = vb.getValue();
            if(v instanceof NewExpr)
            {
                result = false;
                logger.debug("break uses: due to new expr");
                break MISSING_BLOCK_LABEL_396;
            }
            if(v instanceof InvokeExpr)
            {
                result = false;
                logger.debug("break uses: due to invoke expr");
                break MISSING_BLOCK_LABEL_396;
            }
        } while(v instanceof Expr);
        logger.debug((new StringBuilder()).append("test: ").append(v).append(" of kind: ").append(v.getClass()).toString());
        loopStmtsIt = loopStmts.iterator();
_L4:
        if(!loopStmtsIt.hasNext()) goto _L2; else goto _L1
_L1:
        Stmt next = (Stmt)loopStmtsIt.next();
        if(!nset.unitCanWriteTo(next, v) || isConstant(next)) goto _L4; else goto _L3
_L3:
        logger.debug((new StringBuilder()).append("result = false unit can be written to by: ").append(next).toString());
        result = false;
        Iterator defBoxesIt = s.getDefBoxes().iterator();
_L6:
        Value v;
        Iterator loopStmtsIt;
        do
        {
            if(!defBoxesIt.hasNext())
                break MISSING_BLOCK_LABEL_642;
            ValueBox vb = (ValueBox)defBoxesIt.next();
            v = vb.getValue();
            if(v instanceof NewExpr)
            {
                result = false;
                logger.debug("break defs due to new");
                break MISSING_BLOCK_LABEL_642;
            }
            if(v instanceof InvokeExpr)
            {
                result = false;
                logger.debug("break defs due to invoke");
                break MISSING_BLOCK_LABEL_642;
            }
        } while(v instanceof Expr);
        logger.debug((new StringBuilder()).append("test: ").append(v).append(" of kind: ").append(v.getClass()).toString());
        loopStmtsIt = loopStmts.iterator();
_L8:
        if(!loopStmtsIt.hasNext()) goto _L6; else goto _L5
_L5:
        Stmt next = (Stmt)loopStmtsIt.next();
        if(next.equals(s) || (!nset.unitCanWriteTo(next, v) || isConstant(next))) goto _L8; else goto _L7
_L7:
        logger.debug((new StringBuilder()).append("result false: unit can be written to by: ").append(next).toString());
        result = false;
        logger.debug((new StringBuilder()).append("stmt: ").append(s).append(" result: ").append(result).toString());
        if(result)
        {
            s.addTag(new LoopInvariantTag("is loop invariant"));
            s.addTag(new ColorTag(0, "Loop Invariant Analysis"));
        }
        return;
    }

    private boolean isConstant(Stmt s)
    {
        if(s instanceof DefinitionStmt)
        {
            DefinitionStmt ds = (DefinitionStmt)s;
            if(constants.contains(ds.getLeftOp()))
                return true;
        }
        return false;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/annotation/logic/LoopInvariantFinder);
    private ArrayList constants;

}
