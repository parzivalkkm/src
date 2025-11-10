// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PlaceHolder_c.java

package polyglot.ext.jl.types;

import polyglot.types.*;
import polyglot.util.InternalCompilerError;

public class PlaceHolder_c
    implements PlaceHolder
{

    protected PlaceHolder_c()
    {
    }

    public PlaceHolder_c(Type t)
    {
        if(t.isClass())
            name = t.typeSystem().getTransformedClassName(t.toClass());
        else
            throw new InternalCompilerError("Cannot serialize " + t + ".");
    }

    public TypeObject resolve(TypeSystem ts)
    {
        return ts.systemResolver().find(name);
        SemanticException se;
        se;
        throw new InternalCompilerError(se);
    }

    public String translate(Resolver c)
    {
        throw new InternalCompilerError("Cannot translate place holder type.");
    }

    public String toString()
    {
        return "PlaceHolder(" + name + ")";
    }

    String name;
}
