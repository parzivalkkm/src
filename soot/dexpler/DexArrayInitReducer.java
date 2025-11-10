// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DexArrayInitReducer.java

package soot.dexpler;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;
import soot.options.Options;
import soot.toolkits.scalar.UnusedLocalEliminator;
import soot.util.Chain;

public class DexArrayInitReducer extends BodyTransformer
{

    public DexArrayInitReducer()
    {
    }

    public static DexArrayInitReducer v()
    {
        return new DexArrayInitReducer();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        if(!b.getTraps().isEmpty())
            return;
        Unit u1 = null;
        Unit u2 = null;
        Iterator uIt = b.getUnits().snapshotIterator();
        do
        {
            if(!uIt.hasNext())
                break;
            Unit u = (Unit)uIt.next();
            if(!(u instanceof AssignStmt) || !((Stmt)u).getBoxesPointingToThis().isEmpty())
            {
                u1 = null;
                u2 = null;
                continue;
            }
            AssignStmt assignStmt = (AssignStmt)u;
            if(assignStmt.getLeftOp() instanceof ArrayRef)
                if(u1 != null && u2 != null && u2.getBoxesPointingToThis().isEmpty() && assignStmt.getBoxesPointingToThis().isEmpty())
                {
                    ArrayRef arrayRef = (ArrayRef)assignStmt.getLeftOp();
                    Value u1val = ((ValueBox)u1.getDefBoxes().get(0)).getValue();
                    Value u2val = ((ValueBox)u2.getDefBoxes().get(0)).getValue();
                    if(arrayRef.getIndex() == u1val)
                        arrayRef.setIndex(((AssignStmt)u1).getRightOp());
                    else
                    if(arrayRef.getIndex() == u2val)
                        arrayRef.setIndex(((AssignStmt)u2).getRightOp());
                    if(assignStmt.getRightOp() == u1val)
                        assignStmt.setRightOp(((AssignStmt)u1).getRightOp());
                    else
                    if(assignStmt.getRightOp() == u2val)
                        assignStmt.setRightOp(((AssignStmt)u2).getRightOp());
                    Iterator checkIt = b.getUnits().iterator(u);
                    boolean foundU1 = false;
                    boolean foundU2 = false;
                    boolean doneU1 = false;
                    boolean doneU2 = false;
                    do
                    {
                        if(doneU1 && doneU2 || foundU1 && foundU2 || !checkIt.hasNext())
                            break;
                        Unit checkU = (Unit)checkIt.next();
                        Iterator iterator = checkU.getUseBoxes().iterator();
                        do
                        {
                            if(!iterator.hasNext())
                                break;
                            ValueBox vb = (ValueBox)iterator.next();
                            if(!doneU1 && vb.getValue() == u1val)
                                foundU1 = true;
                            if(!doneU2 && vb.getValue() == u2val)
                                foundU2 = true;
                        } while(true);
                        iterator = checkU.getDefBoxes().iterator();
                        do
                        {
                            if(!iterator.hasNext())
                                break;
                            ValueBox vb = (ValueBox)iterator.next();
                            if(vb.getValue() == u1val)
                                doneU1 = true;
                            else
                            if(vb.getValue() == u2val)
                                doneU2 = true;
                        } while(true);
                        if(!checkU.branches())
                            continue;
                        foundU1 = true;
                        foundU2 = true;
                        break;
                    } while(true);
                    if(!foundU1 && (u1val instanceof Local))
                    {
                        b.getUnits().remove(u1);
                        if(Options.v().verbose())
                            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("]    remove 1 ").append(u1).toString());
                    }
                    if(!foundU2 && (u2val instanceof Local))
                    {
                        b.getUnits().remove(u2);
                        if(Options.v().verbose())
                            logger.debug((new StringBuilder()).append("[").append(b.getMethod().getName()).append("]    remove 2 ").append(u2).toString());
                    }
                    u1 = null;
                    u2 = null;
                } else
                {
                    u1 = null;
                    u2 = null;
                    continue;
                }
            if(!(assignStmt.getRightOp() instanceof Constant))
            {
                u1 = null;
                u2 = null;
            } else
            if(u1 == null)
                u1 = assignStmt;
            else
            if(u2 == null)
            {
                u2 = assignStmt;
                if(u1 != null)
                {
                    Value op1 = ((AssignStmt)u1).getLeftOp();
                    if(op1 == ((AssignStmt)u2).getLeftOp())
                    {
                        u1 = u2;
                        u2 = null;
                    }
                }
            } else
            {
                u1 = u2;
                u2 = assignStmt;
            }
        } while(true);
        UnusedLocalEliminator.v().transform(b);
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/dexpler/DexArrayInitReducer);

}
