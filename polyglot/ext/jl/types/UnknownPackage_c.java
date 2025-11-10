// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnknownPackage_c.java

package polyglot.ext.jl.types;

import polyglot.types.*;
import polyglot.util.InternalCompilerError;

// Referenced classes of package polyglot.ext.jl.types:
//            Package_c

public class UnknownPackage_c extends Package_c
    implements UnknownPackage
{

    protected UnknownPackage_c()
    {
    }

    public UnknownPackage_c(TypeSystem ts)
    {
        super(ts);
    }

    public boolean isCanonical()
    {
        return false;
    }

    public String translate(Resolver c)
    {
        throw new InternalCompilerError("Cannot translate an unknown package.");
    }

    public String toString()
    {
        return "<unknown>";
    }
}
