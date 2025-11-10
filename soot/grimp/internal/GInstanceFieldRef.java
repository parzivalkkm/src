// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GInstanceFieldRef.java

package soot.grimp.internal;

import soot.SootFieldRef;
import soot.Value;
import soot.grimp.Grimp;
import soot.grimp.Precedence;
import soot.jimple.internal.AbstractInstanceFieldRef;

public class GInstanceFieldRef extends AbstractInstanceFieldRef
    implements Precedence
{

    public GInstanceFieldRef(Value base, SootFieldRef fieldRef)
    {
        super(Grimp.v().newObjExprBox(base), fieldRef);
    }

    private String toString(Value op, String opString, String rightString)
    {
        String leftOp = opString;
        if((op instanceof Precedence) && ((Precedence)op).getPrecedence() < getPrecedence())
            leftOp = (new StringBuilder()).append("(").append(leftOp).append(")").toString();
        return (new StringBuilder()).append(leftOp).append(rightString).toString();
    }

    public String toString()
    {
        return toString(getBase(), getBase().toString(), (new StringBuilder()).append(".").append(fieldRef.getSignature()).toString());
    }

    public int getPrecedence()
    {
        return 950;
    }

    public Object clone()
    {
        return new GInstanceFieldRef(Grimp.cloneIfNecessary(getBase()), fieldRef);
    }
}
