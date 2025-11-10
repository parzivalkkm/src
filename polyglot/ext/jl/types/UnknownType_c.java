// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnknownType_c.java

package polyglot.ext.jl.types;

import polyglot.types.*;
import polyglot.util.InternalCompilerError;

// Referenced classes of package polyglot.ext.jl.types:
//            Type_c

public class UnknownType_c extends Type_c
    implements UnknownType
{

    protected UnknownType_c()
    {
    }

    public UnknownType_c(TypeSystem ts)
    {
        super(ts);
    }

    public boolean isCanonical()
    {
        return false;
    }

    public String translate(Resolver c)
    {
        throw new InternalCompilerError("Cannot translate an unknown type.");
    }

    public String toString()
    {
        return "<unknown>";
    }
}
