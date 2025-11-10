// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructorFolder.java

package soot.grimp.toolkits.base;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.grimp.Grimp;
import soot.grimp.GrimpBody;
import soot.jimple.*;
import soot.options.Options;
import soot.toolkits.scalar.LocalUses;
import soot.toolkits.scalar.UnitValueBoxPair;
import soot.util.Chain;

public class ConstructorFolder extends BodyTransformer
{

    public ConstructorFolder(soot.Singletons.Global g)
    {
    }

    public static ConstructorFolder v()
    {
        return G.v().soot_grimp_toolkits_base_ConstructorFolder();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        GrimpBody body = (GrimpBody)b;
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(body.getMethod().getName()).append("] Folding constructors...").toString());
        Chain units = body.getUnits();
        List stmtList = new ArrayList();
        stmtList.addAll(units);
        Iterator it = stmtList.iterator();
        LocalUses localUses = soot.toolkits.scalar.LocalUses.Factory.newLocalUses(b);
        do
        {
            if(!it.hasNext())
                break;
            Stmt s = (Stmt)it.next();
            if(s instanceof AssignStmt)
            {
                Value lhs = ((AssignStmt)s).getLeftOp();
                if(lhs instanceof Local)
                {
                    Value rhs = ((AssignStmt)s).getRightOp();
                    if(rhs instanceof NewExpr)
                    {
                        List lu = localUses.getUsesOf(s);
                        Iterator luIter = lu.iterator();
                        boolean MadeNewInvokeExpr = false;
                        do
                        {
                            if(!luIter.hasNext())
                                break;
                            Unit use = ((UnitValueBoxPair)(UnitValueBoxPair)luIter.next()).unit;
                            if(use instanceof InvokeStmt)
                            {
                                InvokeStmt is = (InvokeStmt)use;
                                if((is.getInvokeExpr() instanceof SpecialInvokeExpr) && lhs == ((SpecialInvokeExpr)is.getInvokeExpr()).getBase())
                                {
                                    SpecialInvokeExpr oldInvoke = (SpecialInvokeExpr)is.getInvokeExpr();
                                    LinkedList invokeArgs = new LinkedList();
                                    for(int i = 0; i < oldInvoke.getArgCount(); i++)
                                        invokeArgs.add(oldInvoke.getArg(i));

                                    AssignStmt constructStmt = Grimp.v().newAssignStmt((AssignStmt)s);
                                    constructStmt.setRightOp(Grimp.v().newNewInvokeExpr(((NewExpr)rhs).getBaseType(), oldInvoke.getMethodRef(), invokeArgs));
                                    MadeNewInvokeExpr = true;
                                    use.redirectJumpsToThisTo(constructStmt);
                                    units.insertBefore(constructStmt, use);
                                    units.remove(use);
                                }
                            }
                        } while(true);
                        if(MadeNewInvokeExpr)
                            units.remove(s);
                    }
                }
            }
        } while(true);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/grimp/toolkits/base/ConstructorFolder);

}
