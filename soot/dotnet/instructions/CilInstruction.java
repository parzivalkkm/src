// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CilInstruction.java

package soot.dotnet.instructions;

import soot.Body;
import soot.Value;

public interface CilInstruction
{

    public abstract void jimplify(Body body);

    public abstract Value jimplifyExpr(Body body);
}
