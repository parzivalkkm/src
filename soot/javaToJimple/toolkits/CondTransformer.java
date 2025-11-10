// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CondTransformer.java

package soot.javaToJimple.toolkits;

import java.util.Iterator;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.*;
import soot.jimple.*;

public class CondTransformer extends BodyTransformer
{

    public CondTransformer(soot.Singletons.Global g)
    {
        stmtSeq = new Stmt[6];
        sameGoto = true;
    }

    public static CondTransformer v()
    {
        return G.v().soot_javaToJimple_toolkits_CondTransformer();
    }

    protected void internalTransform(Body b, String phaseName, Map options)
    {
        boolean change = true;
        do
        {
            if(!change)
                break;
            Iterator it = b.getUnits().iterator();
            int pos = 0;
            do
            {
                if(!it.hasNext())
                    break;
                change = false;
                Stmt s = (Stmt)it.next();
                if(testStmtSeq(s, pos))
                    pos++;
                if(pos != 6)
                    continue;
                change = true;
                break;
            } while(true);
            if(change)
            {
                transformBody(b, (Stmt)it.next());
                pos = 0;
                stmtSeq = new Stmt[6];
            }
        } while(true);
    }

    private void transformBody(Body b, Stmt next)
    {
        Stmt newTarget = null;
        Stmt oldTarget = null;
        if(sameGoto)
        {
            newTarget = ((IfStmt)stmtSeq[5]).getTarget();
        } else
        {
            newTarget = next;
            oldTarget = ((IfStmt)stmtSeq[5]).getTarget();
        }
        ((IfStmt)stmtSeq[0]).setTarget(newTarget);
        ((IfStmt)stmtSeq[1]).setTarget(newTarget);
        for(int i = 2; i <= 5; i++)
            b.getUnits().remove(stmtSeq[i]);

        if(!sameGoto)
            b.getUnits().insertAfter(Jimple.v().newGotoStmt(oldTarget), stmtSeq[1]);
    }

    private boolean testStmtSeq(Stmt s, int pos)
    {
        switch(pos)
        {
        default:
            break;

        case 0: // '\0'
            if(s instanceof IfStmt)
            {
                stmtSeq[pos] = s;
                return true;
            }
            break;

        case 1: // '\001'
            if((s instanceof IfStmt) && sameTarget(stmtSeq[pos - 1], s))
            {
                stmtSeq[pos] = s;
                return true;
            }
            break;

        case 2: // '\002'
            if(!(s instanceof AssignStmt))
                break;
            stmtSeq[pos] = s;
            if((((AssignStmt)s).getRightOp() instanceof IntConstant) && ((IntConstant)((AssignStmt)s).getRightOp()).value == 0)
                sameGoto = false;
            return true;

        case 3: // '\003'
            if(s instanceof GotoStmt)
            {
                stmtSeq[pos] = s;
                return true;
            }
            break;

        case 4: // '\004'
            if((s instanceof AssignStmt) && isTarget(((IfStmt)stmtSeq[0]).getTarget(), s) && sameLocal(stmtSeq[2], s))
            {
                stmtSeq[pos] = s;
                return true;
            }
            break;

        case 5: // '\005'
            if(!(s instanceof IfStmt))
                break;
            if(isTarget((Stmt)((GotoStmt)stmtSeq[3]).getTarget(), s) && sameCondLocal(stmtSeq[4], s) && (((IfStmt)s).getCondition() instanceof EqExpr))
            {
                stmtSeq[pos] = s;
                return true;
            }
            if(isTarget((Stmt)((GotoStmt)stmtSeq[3]).getTarget(), s) && sameCondLocal(stmtSeq[4], s))
            {
                stmtSeq[pos] = s;
                sameGoto = false;
                return true;
            }
            break;
        }
        return false;
    }

    private boolean sameTarget(Stmt s1, Stmt s2)
    {
        IfStmt is1 = (IfStmt)s1;
        IfStmt is2 = (IfStmt)s2;
        return is1.getTarget().equals(is2.getTarget());
    }

    private boolean isTarget(Stmt s1, Stmt s)
    {
        return s1.equals(s);
    }

    private boolean sameLocal(Stmt s1, Stmt s2)
    {
        AssignStmt as1 = (AssignStmt)s1;
        AssignStmt as2 = (AssignStmt)s2;
        return as1.getLeftOp().equals(as2.getLeftOp());
    }

    private boolean sameCondLocal(Stmt s1, Stmt s2)
    {
        AssignStmt as1 = (AssignStmt)s1;
        IfStmt is2 = (IfStmt)s2;
        if(is2.getCondition() instanceof BinopExpr)
        {
            BinopExpr bs2 = (BinopExpr)is2.getCondition();
            if(as1.getLeftOp().equals(bs2.getOp1()))
                return true;
        }
        return false;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/javaToJimple/toolkits/CondTransformer);
    private static final int SEQ_LENGTH = 6;
    private Stmt stmtSeq[];
    private boolean sameGoto;

}
