// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VarInstance_c.java

package polyglot.ext.jl.types;

import polyglot.types.*;
import polyglot.util.Position;

// Referenced classes of package polyglot.ext.jl.types:
//            TypeObject_c

public abstract class VarInstance_c extends TypeObject_c
    implements VarInstance
{

    protected VarInstance_c()
    {
    }

    public VarInstance_c(TypeSystem ts, Position pos, Flags flags, Type type, String name)
    {
        super(ts, pos);
        this.flags = flags;
        this.type = type;
        this.name = name;
    }

    public boolean isConstant()
    {
        return isConstant;
    }

    public Object constantValue()
    {
        return constantValue;
    }

    public Flags flags()
    {
        return flags;
    }

    public Type type()
    {
        return type;
    }

    public String name()
    {
        return name;
    }

    public int hashCode()
    {
        return flags.hashCode() + name.hashCode();
    }

    public boolean equalsImpl(TypeObject o)
    {
        if(o instanceof VarInstance)
        {
            VarInstance i = (VarInstance)o;
            return flags.equals(i.flags()) && ts.equals(type, i.type()) && name.equals(i.name());
        } else
        {
            return false;
        }
    }

    public boolean isCanonical()
    {
        return true;
    }

    public void setType(Type type)
    {
        this.type = type;
    }

    public void setFlags(Flags flags)
    {
        this.flags = flags;
    }

    protected Flags flags;
    protected Type type;
    protected String name;
    protected Object constantValue;
    protected boolean isConstant;
}
