// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   NullType_c.java

package polyglot.ext.jl.types;

import polyglot.types.*;
import polyglot.util.InternalCompilerError;

// Referenced classes of package polyglot.ext.jl.types:
//            Type_c

public class NullType_c extends Type_c
    implements NullType
{

    protected NullType_c()
    {
    }

    public NullType_c(TypeSystem ts)
    {
        super(ts);
    }

    public String translate(Resolver c)
    {
        throw new InternalCompilerError("Cannot translate a null type.");
    }

    public String toString()
    {
        return "type(null)";
    }

    public boolean equalsImpl(TypeObject t)
    {
        return t instanceof NullType;
    }

    public int hashCode()
    {
        return 0x5c7b2a;
    }

    public boolean isCanonical()
    {
        return true;
    }

    public boolean isNull()
    {
        return true;
    }

    public NullType toNull()
    {
        return this;
    }

    public boolean descendsFromImpl(Type ancestor)
    {
        if(ancestor.isNull())
            return false;
        return ancestor.isReference();
    }

    public boolean isImplicitCastValidImpl(Type toType)
    {
        return toType.isNull() || toType.isReference();
    }

    public boolean isCastValidImpl(Type toType)
    {
        return toType.isNull() || toType.isReference();
    }
}
