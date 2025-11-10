// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InitializerInstance_c.java

package polyglot.ext.jl.types;

import polyglot.types.*;
import polyglot.util.Position;

// Referenced classes of package polyglot.ext.jl.types:
//            TypeObject_c

public class InitializerInstance_c extends TypeObject_c
    implements InitializerInstance
{

    protected InitializerInstance_c()
    {
    }

    public InitializerInstance_c(TypeSystem ts, Position pos, ClassType container, Flags flags)
    {
        super(ts, pos);
        this.container = container;
        this.flags = flags;
    }

    public ReferenceType container()
    {
        return container;
    }

    public InitializerInstance container(ClassType container)
    {
        if(this.container != container)
        {
            InitializerInstance_c n = (InitializerInstance_c)copy();
            n.container = container;
            return n;
        } else
        {
            return this;
        }
    }

    public Flags flags()
    {
        return flags;
    }

    public InitializerInstance flags(Flags flags)
    {
        if(!flags.equals(this.flags))
        {
            InitializerInstance_c n = (InitializerInstance_c)copy();
            n.flags = flags;
            return n;
        } else
        {
            return this;
        }
    }

    public int hashCode()
    {
        return container.hashCode() + flags.hashCode();
    }

    public boolean equalsImpl(TypeObject o)
    {
        if(o instanceof InitializerInstance)
        {
            InitializerInstance i = (InitializerInstance)o;
            return flags.equals(i.flags()) && ts.equals(container, i.container());
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        return flags.translate() + "initializer";
    }

    public boolean isCanonical()
    {
        return true;
    }

    protected ClassType container;
    protected Flags flags;
}
