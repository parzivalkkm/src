// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GIdentityStmt.java

package soot.grimp.internal;

import soot.Value;
import soot.grimp.Grimp;
import soot.jimple.internal.JIdentityStmt;

public class GIdentityStmt extends JIdentityStmt
{

    public GIdentityStmt(Value local, Value identityValue)
    {
        super(Grimp.v().newLocalBox(local), Grimp.v().newIdentityRefBox(identityValue));
    }

    public Object clone()
    {
        return new GIdentityStmt(Grimp.cloneIfNecessary(getLeftOp()), Grimp.cloneIfNecessary(getRightOp()));
    }
}
