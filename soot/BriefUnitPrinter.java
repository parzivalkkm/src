// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   BriefUnitPrinter.java

package soot;

import soot.jimple.CaughtExceptionRef;
import soot.jimple.IdentityRef;
import soot.jimple.ParameterRef;
import soot.jimple.Stmt;
import soot.jimple.ThisRef;

// Referenced classes of package soot:
//            LabeledUnitPrinter, Unit, SootMethodRef, SootMethod, 
//            SootClass, SootFieldRef, SootField, Type, 
//            Body

public class BriefUnitPrinter extends LabeledUnitPrinter
{

    public BriefUnitPrinter(Body body)
    {
        super(body);
        eatSpace = false;
    }

    public void startUnit(Unit u)
    {
        super.startUnit(u);
        baf = !(u instanceof Stmt);
    }

    public void methodRef(SootMethodRef m)
    {
        handleIndent();
        if(!baf && m.resolve().isStatic())
        {
            output.append(m.getDeclaringClass().getName());
            literal(".");
        }
        output.append(m.name());
    }

    public void fieldRef(SootFieldRef f)
    {
        handleIndent();
        if(baf || f.resolve().isStatic())
        {
            output.append(f.declaringClass().getName());
            literal(".");
        }
        output.append(f.name());
    }

    public void identityRef(IdentityRef r)
    {
        handleIndent();
        if(r instanceof ThisRef)
            literal("@this");
        else
        if(r instanceof ParameterRef)
        {
            ParameterRef pr = (ParameterRef)r;
            literal((new StringBuilder()).append("@parameter").append(pr.getIndex()).toString());
        } else
        if(r instanceof CaughtExceptionRef)
            literal("@caughtexception");
        else
            throw new RuntimeException();
    }

    public void literal(String s)
    {
        handleIndent();
        if(eatSpace && " ".equals(s))
        {
            eatSpace = false;
            return;
        }
        eatSpace = false;
        if(!baf)
        {
            String s1 = s;
            byte byte0 = -1;
            switch(s1.hashCode())
            {
            case 1964705894: 
                if(s1.equals("staticinvoke"))
                    byte0 = 0;
                break;

            case 1099738947: 
                if(s1.equals("virtualinvoke"))
                    byte0 = 1;
                break;

            case -1708842255: 
                if(s1.equals("interfaceinvoke"))
                    byte0 = 2;
                break;
            }
            switch(byte0)
            {
            case 0: // '\0'
            case 1: // '\001'
            case 2: // '\002'
                eatSpace = true;
                return;
            }
        }
        output.append(s);
    }

    public void type(Type t)
    {
        handleIndent();
        output.append(t.toString());
    }

    private boolean baf;
    private boolean eatSpace;
}
