// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IdentityStmt.java

package soot.jimple;

import soot.IdentityUnit;
import soot.Value;

// Referenced classes of package soot.jimple:
//            DefinitionStmt

public interface IdentityStmt
    extends DefinitionStmt, IdentityUnit
{

    public abstract void setLeftOp(Value value);

    public abstract void setRightOp(Value value);
}
