// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnknownQualifier_c.java

package polyglot.ext.jl.types;

import polyglot.types.*;

// Referenced classes of package polyglot.ext.jl.types:
//            TypeObject_c

public class UnknownQualifier_c extends TypeObject_c
    implements UnknownQualifier
{

    public UnknownQualifier_c(TypeSystem ts)
    {
        super(ts);
    }

    public boolean isCanonical()
    {
        return false;
    }

    public boolean isPackage()
    {
        return false;
    }

    public boolean isType()
    {
        return false;
    }

    public Package toPackage()
    {
        return null;
    }

    public Type toType()
    {
        return null;
    }

    public String toString()
    {
        return "<unknown>";
    }
}
