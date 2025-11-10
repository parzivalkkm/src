// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NaiveSideEffectTester.java

package soot.jimple;

import java.util.Iterator;
import java.util.List;
import soot.*;

// Referenced classes of package soot.jimple:
//            Stmt, Constant, Expr, InstanceFieldRef

public class NaiveSideEffectTester
    implements SideEffectTester
{

    public NaiveSideEffectTester()
    {
    }

    public void newMethod(SootMethod sootmethod)
    {
    }

    public boolean unitCanReadFrom(Unit u, Value v)
    {
        Iterator useIt;
        Stmt s = (Stmt)u;
        if(v instanceof Constant)
            return false;
        if(v instanceof Expr)
            throw new RuntimeException("can't deal with expr");
        if(s.containsInvokeExpr() && !(v instanceof Local))
            return true;
        useIt = u.getUseBoxes().iterator();
_L2:
        Value use;
        Iterator vUseIt;
        if(!useIt.hasNext())
            break MISSING_BLOCK_LABEL_142;
        use = (Value)useIt.next();
        if(use.equivTo(v))
            return true;
        vUseIt = v.getUseBoxes().iterator();
_L4:
        if(!vUseIt.hasNext()) goto _L2; else goto _L1
_L1:
        if(!use.equivTo(vUseIt.next())) goto _L4; else goto _L3
_L3:
        return true;
        return false;
    }

    public boolean unitCanWriteTo(Unit u, Value v)
    {
        Stmt s = (Stmt)u;
        if(v instanceof Constant)
            return false;
        if(v instanceof Expr)
            throw new RuntimeException("can't deal with expr");
        if(s.containsInvokeExpr() && !(v instanceof Local))
            return true;
        for(Iterator defIt = u.getDefBoxes().iterator(); defIt.hasNext();)
        {
            Value def = ((ValueBox)(ValueBox)defIt.next()).getValue();
            for(Iterator useIt = v.getUseBoxes().iterator(); useIt.hasNext();)
            {
                Value use = ((ValueBox)useIt.next()).getValue();
                if(def.equivTo(use))
                    return true;
            }

            if(def.equivTo(v))
                return true;
            if((v instanceof InstanceFieldRef) && (def instanceof InstanceFieldRef) && ((InstanceFieldRef)v).getField() == ((InstanceFieldRef)def).getField())
                return true;
        }

        return false;
    }
}
