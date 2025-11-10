// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NormalUnitPrinter.java

package soot;

import soot.jimple.CaughtExceptionRef;
import soot.jimple.IdentityRef;
import soot.jimple.ParameterRef;
import soot.jimple.ThisRef;

// Referenced classes of package soot:
//            LabeledUnitPrinter, Type, SootMethodRef, SootFieldRef, 
//            Body

public class NormalUnitPrinter extends LabeledUnitPrinter
{

    public NormalUnitPrinter(Body body)
    {
        super(body);
    }

    public void type(Type t)
    {
        handleIndent();
        output.append(t != null ? t.toQuotedString() : "<null>");
    }

    public void methodRef(SootMethodRef m)
    {
        handleIndent();
        output.append(m.getSignature());
    }

    public void fieldRef(SootFieldRef f)
    {
        handleIndent();
        output.append(f.getSignature());
    }

    public void identityRef(IdentityRef r)
    {
        handleIndent();
        if(r instanceof ThisRef)
        {
            literal("@this: ");
            type(r.getType());
        } else
        if(r instanceof ParameterRef)
        {
            ParameterRef pr = (ParameterRef)r;
            literal((new StringBuilder()).append("@parameter").append(pr.getIndex()).append(": ").toString());
            type(r.getType());
        } else
        if(r instanceof CaughtExceptionRef)
            literal("@caughtexception");
        else
            throw new RuntimeException();
    }

    public void literal(String s)
    {
        handleIndent();
        output.append(s);
    }
}
