// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DavaUnitPrinter.java

package soot.dava;

import soot.*;
import soot.dava.toolkits.base.renamer.RemoveFullyQualifiedName;
import soot.jimple.*;

// Referenced classes of package soot.dava:
//            DavaBody

public class DavaUnitPrinter extends AbstractUnitPrinter
{

    public DavaUnitPrinter(DavaBody body)
    {
        eatSpace = false;
        this.body = body;
    }

    public void methodRef(SootMethodRef m)
    {
        handleIndent();
        output.append(m.getName());
    }

    public void fieldRef(SootFieldRef f)
    {
        handleIndent();
        output.append(f.name());
    }

    public void identityRef(IdentityRef r)
    {
        handleIndent();
        if(r instanceof ThisRef)
            literal("this");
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
        output.append(s);
    }

    public void type(Type t)
    {
        handleIndent();
        if(t instanceof RefType)
        {
            SootClass sootClass = ((RefType)t).getSootClass();
            String name = sootClass.getJavaStyleName();
            if(!name.equals(sootClass.toString()))
                name = RemoveFullyQualifiedName.getReducedName(body.getImportList(), sootClass.toString(), t);
            output.append(name);
        } else
        if(t instanceof ArrayType)
            ((ArrayType)t).toString(this);
        else
            output.append(t.toString());
    }

    public void unitRef(Unit u, boolean branchTarget)
    {
        throw new RuntimeException("Dava doesn't have unit references!");
    }

    public void constant(Constant c)
    {
        if(c instanceof ClassConstant)
        {
            handleIndent();
            output.append(((ClassConstant)c).value.replace('/', '.')).append(".class");
        } else
        {
            super.constant(c);
        }
    }

    public void addNot()
    {
        output.append(" !");
    }

    public void addAggregatedOr()
    {
        output.append(" || ");
    }

    public void addAggregatedAnd()
    {
        output.append(" && ");
    }

    public void addLeftParen()
    {
        output.append(" (");
    }

    public void addRightParen()
    {
        output.append(") ");
    }

    public void printString(String s)
    {
        output.append(s);
    }

    private boolean eatSpace;
    DavaBody body;
}
