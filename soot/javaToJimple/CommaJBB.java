// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CommaJBB.java

package soot.javaToJimple;

import polyglot.ast.Expr;
import soot.Value;
import soot.javaToJimple.jj.ast.JjComma_c;

// Referenced classes of package soot.javaToJimple:
//            AbstractJimpleBodyBuilder

public class CommaJBB extends AbstractJimpleBodyBuilder
{

    public CommaJBB()
    {
    }

    protected Value createAggressiveExpr(Expr expr, boolean redAggr, boolean revIfNec)
    {
        if(expr instanceof JjComma_c)
            return getCommaLocal((JjComma_c)expr);
        else
            return ext().createAggressiveExpr(expr, redAggr, revIfNec);
    }

    private Value getCommaLocal(JjComma_c comma)
    {
        base().createAggressiveExpr(comma.first(), false, false);
        Value val = base().createAggressiveExpr(comma.second(), false, false);
        return val;
    }
}
