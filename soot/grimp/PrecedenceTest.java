// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PrecedenceTest.java

package soot.grimp;

import soot.Value;
import soot.ValueBox;

// Referenced classes of package soot.grimp:
//            Precedence

public class PrecedenceTest
{

    public PrecedenceTest()
    {
    }

    public static boolean needsBrackets(ValueBox subExprBox, Value expr)
    {
        Value sub = subExprBox.getValue();
        if(!(sub instanceof Precedence))
        {
            return false;
        } else
        {
            Precedence subP = (Precedence)sub;
            Precedence exprP = (Precedence)expr;
            return subP.getPrecedence() < exprP.getPrecedence();
        }
    }

    public static boolean needsBracketsRight(ValueBox subExprBox, Value expr)
    {
        Value sub = subExprBox.getValue();
        if(!(sub instanceof Precedence))
        {
            return false;
        } else
        {
            Precedence subP = (Precedence)sub;
            Precedence exprP = (Precedence)expr;
            return subP.getPrecedence() <= exprP.getPrecedence();
        }
    }
}
