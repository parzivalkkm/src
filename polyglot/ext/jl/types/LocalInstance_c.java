// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalInstance_c.java

package polyglot.ext.jl.types;

import polyglot.types.*;
import polyglot.util.InternalCompilerError;
import polyglot.util.Position;

// Referenced classes of package polyglot.ext.jl.types:
//            VarInstance_c

public class LocalInstance_c extends VarInstance_c
    implements LocalInstance
{

    protected LocalInstance_c()
    {
    }

    public LocalInstance_c(TypeSystem ts, Position pos, Flags flags, Type type, String name)
    {
        super(ts, pos, flags, type, name);
    }

    public void setConstantValue(Object constantValue)
    {
        if(constantValue != null && !(constantValue instanceof Boolean) && !(constantValue instanceof Number) && !(constantValue instanceof Character) && !(constantValue instanceof String))
        {
            throw new InternalCompilerError("Can only set constant value to a primitive or String.");
        } else
        {
            this.constantValue = constantValue;
            isConstant = true;
            return;
        }
    }

    public LocalInstance constantValue(Object constantValue)
    {
        if(this.constantValue != constantValue)
        {
            LocalInstance_c n = (LocalInstance_c)copy();
            n.setConstantValue(constantValue);
            return n;
        } else
        {
            return this;
        }
    }

    public LocalInstance flags(Flags flags)
    {
        if(!flags.equals(this.flags))
        {
            LocalInstance_c n = (LocalInstance_c)copy();
            n.flags = flags;
            return n;
        } else
        {
            return this;
        }
    }

    public LocalInstance name(String name)
    {
        if(name != null && !name.equals(this.name) || name == null && name != this.name)
        {
            LocalInstance_c n = (LocalInstance_c)copy();
            n.name = name;
            return n;
        } else
        {
            return this;
        }
    }

    public LocalInstance type(Type type)
    {
        if(this.type != type)
        {
            LocalInstance_c n = (LocalInstance_c)copy();
            n.type = type;
            return n;
        } else
        {
            return this;
        }
    }

    public boolean equalsImpl(TypeObject o)
    {
        if(o instanceof LocalInstance)
        {
            LocalInstance i = (LocalInstance)o;
            return super.equalsImpl(i);
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        return "local " + flags.translate() + type + " " + name + (constantValue == null ? "" : " = " + constantValue);
    }

    public boolean isCanonical()
    {
        return type.isCanonical();
    }
}
