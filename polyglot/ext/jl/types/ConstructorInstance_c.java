// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ConstructorInstance_c.java

package polyglot.ext.jl.types;

import java.util.ArrayList;
import java.util.List;
import polyglot.types.*;
import polyglot.util.CollectionUtil;
import polyglot.util.Position;

// Referenced classes of package polyglot.ext.jl.types:
//            ProcedureInstance_c, TypeSystem_c

public class ConstructorInstance_c extends ProcedureInstance_c
    implements ConstructorInstance
{

    protected ConstructorInstance_c()
    {
    }

    public ConstructorInstance_c(TypeSystem ts, Position pos, ClassType container, Flags flags, List formalTypes, List excTypes)
    {
        super(ts, pos, container, flags, formalTypes, excTypes);
    }

    public ConstructorInstance flags(Flags flags)
    {
        if(!flags.equals(this.flags))
        {
            ConstructorInstance_c n = (ConstructorInstance_c)copy();
            n.flags = flags;
            return n;
        } else
        {
            return this;
        }
    }

    public ConstructorInstance formalTypes(List l)
    {
        if(!CollectionUtil.equals(formalTypes, l))
        {
            ConstructorInstance_c n = (ConstructorInstance_c)copy();
            n.formalTypes = new ArrayList(l);
            return n;
        } else
        {
            return this;
        }
    }

    public ConstructorInstance throwTypes(List l)
    {
        if(!CollectionUtil.equals(excTypes, l))
        {
            ConstructorInstance_c n = (ConstructorInstance_c)copy();
            n.excTypes = new ArrayList(l);
            return n;
        } else
        {
            return this;
        }
    }

    public ConstructorInstance container(ClassType container)
    {
        if(this.container != container)
        {
            ConstructorInstance_c n = (ConstructorInstance_c)copy();
            n.container = container;
            return n;
        } else
        {
            return this;
        }
    }

    public String toString()
    {
        return designator() + " " + flags.translate() + signature();
    }

    public String signature()
    {
        return container + "(" + TypeSystem_c.listToString(formalTypes) + ")";
    }

    public String designator()
    {
        return "constructor";
    }

    public boolean equalsImpl(TypeObject o)
    {
        if(!(o instanceof ConstructorInstance))
            return false;
        else
            return super.equalsImpl(o);
    }

    public boolean isCanonical()
    {
        return container.isCanonical() && listIsCanonical(formalTypes) && listIsCanonical(excTypes);
    }
}
