// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PartialConstructorFolder.java

package soot.jimple.toolkits.base;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.options.Options;
import soot.tagkit.SourceLnPosTag;
import soot.toolkits.scalar.LocalUses;
import soot.toolkits.scalar.UnitValueBoxPair;
import soot.util.Chain;

public class PartialConstructorFolder extends BodyTransformer
{

    public PartialConstructorFolder()
    {
    }

    public void setTypes(List t)
    {
        types = t;
    }

    public List getTypes()
    {
        return types;
    }

    public void internalTransform(Body b, String phaseName, Map options)
    {
        JimpleBody body = (JimpleBody)b;
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(body.getMethod().getName()).append("] Folding Jimple constructors...").toString());
        Chain units = body.getUnits();
        List stmtList = new ArrayList(units);
        LocalUses localUses = soot.toolkits.scalar.LocalUses.Factory.newLocalUses(body);
        Iterator nextStmtIt = stmtList.iterator();
        nextStmtIt.next();
        Iterator iterator = stmtList.iterator();
        do
        {
            if(!iterator.hasNext())
                break;
            Unit u = (Unit)iterator.next();
            if(!(u instanceof AssignStmt))
                continue;
            AssignStmt as = (AssignStmt)u;
            Value lhs = as.getLeftOp();
            if(!(lhs instanceof Local))
                continue;
            Value rhs = as.getRightOp();
            if(!(rhs instanceof NewExpr))
                continue;
            if(nextStmtIt.hasNext())
            {
                Unit next = (Unit)nextStmtIt.next();
                if(next instanceof InvokeStmt)
                {
                    InvokeExpr ie = ((InvokeStmt)next).getInvokeExpr();
                    if(ie instanceof SpecialInvokeExpr)
                    {
                        SpecialInvokeExpr invokeExpr = (SpecialInvokeExpr)ie;
                        if(invokeExpr.getBase() == lhs)
                            break;
                    }
                }
            }
            if(types.contains(((NewExpr)rhs).getType()))
            {
                boolean madeNewInvokeExpr = false;
                Iterator iterator1 = localUses.getUsesOf(u).iterator();
                do
                {
                    if(!iterator1.hasNext())
                        break;
                    UnitValueBoxPair uvb = (UnitValueBoxPair)iterator1.next();
                    Unit use = uvb.unit;
                    if(use instanceof InvokeStmt)
                    {
                        InvokeExpr ie = ((InvokeStmt)use).getInvokeExpr();
                        if((ie instanceof SpecialInvokeExpr) && lhs == ((SpecialInvokeExpr)ie).getBase())
                        {
                            AssignStmt constructStmt = Jimple.v().newAssignStmt(lhs, rhs);
                            constructStmt.setRightOp(Jimple.v().newNewExpr(((NewExpr)rhs).getBaseType()));
                            madeNewInvokeExpr = true;
                            use.redirectJumpsToThisTo(constructStmt);
                            units.insertBefore(constructStmt, use);
                            constructStmt.addTag(u.getTag("SourceLnPosTag"));
                        }
                    }
                } while(true);
                if(madeNewInvokeExpr)
                    units.remove(u);
            }
        } while(true);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/toolkits/base/PartialConstructorFolder);
    private List types;

}
