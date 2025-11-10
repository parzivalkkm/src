// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ProcedureInstance_c.java

package polyglot.ext.jl.types;

import java.util.*;
import polyglot.types.*;
import polyglot.util.*;

// Referenced classes of package polyglot.ext.jl.types:
//            TypeObject_c

public abstract class ProcedureInstance_c extends TypeObject_c
    implements ProcedureInstance
{

    protected ProcedureInstance_c()
    {
    }

    public ProcedureInstance_c(TypeSystem ts, Position pos, ReferenceType container, Flags flags, List formalTypes, List excTypes)
    {
        super(ts, pos);
        this.container = container;
        this.flags = flags;
        this.formalTypes = TypedList.copyAndCheck(formalTypes, polyglot.types.Type.class, true);
        this.excTypes = TypedList.copyAndCheck(excTypes, polyglot.types.Type.class, true);
    }

    public ReferenceType container()
    {
        return container;
    }

    public Flags flags()
    {
        return flags;
    }

    public List formalTypes()
    {
        return Collections.unmodifiableList(formalTypes);
    }

    public List throwTypes()
    {
        return Collections.unmodifiableList(excTypes);
    }

    public int hashCode()
    {
        return container.hashCode() + flags.hashCode();
    }

    public boolean equalsImpl(TypeObject o)
    {
        if(o instanceof ProcedureInstance)
        {
            ProcedureInstance i = (ProcedureInstance)o;
            return flags.equals(i.flags()) && ts.equals(container, i.container()) && ts.hasFormals(this, i.formalTypes());
        } else
        {
            return false;
        }
    }

    protected boolean listIsCanonical(List l)
    {
        for(Iterator i = l.iterator(); i.hasNext();)
        {
            TypeObject o = (TypeObject)i.next();
            if(!o.isCanonical())
                return false;
        }

        return true;
    }

    public final boolean moreSpecific(ProcedureInstance p)
    {
        return ts.moreSpecific(this, p);
    }

    public boolean moreSpecificImpl(ProcedureInstance p)
    {
        ProcedureInstance p1 = this;
        ProcedureInstance p2 = p;
        ReferenceType t1 = p1.container();
        ReferenceType t2 = p2.container();
        if(t1.isClass() && t2.isClass())
        {
            if(!t1.isSubtype(t2) && !t1.toClass().isEnclosed(t2.toClass()))
                return false;
        } else
        if(!t1.isSubtype(t2))
            return false;
        return p2.callValid(p1.formalTypes());
    }

    public final boolean hasFormals(List formalTypes)
    {
        return ts.hasFormals(this, formalTypes);
    }

    public boolean hasFormalsImpl(List formalTypes)
    {
        List l1 = formalTypes();
        List l2 = formalTypes;
        Iterator i1 = l1.iterator();
        Iterator i2;
        for(i2 = l2.iterator(); i1.hasNext() && i2.hasNext();)
        {
            Type t1 = (Type)i1.next();
            Type t2 = (Type)i2.next();
            if(!ts.equals(t1, t2))
                return false;
        }

        return !i1.hasNext() && !i2.hasNext();
    }

    public final boolean throwsSubset(ProcedureInstance p)
    {
        return ts.throwsSubset(this, p);
    }

    public boolean throwsSubsetImpl(ProcedureInstance p)
    {
        SubtypeSet s1 = new SubtypeSet(ts.Throwable());
        SubtypeSet s2 = new SubtypeSet(ts.Throwable());
        s1.addAll(throwTypes());
        s2.addAll(p.throwTypes());
        for(Iterator i = s1.iterator(); i.hasNext();)
        {
            Type t = (Type)i.next();
            if(!ts.isUncheckedException(t) && !s2.contains(t))
                return false;
        }

        return true;
    }

    public final boolean callValid(List argTypes)
    {
        return ts.callValid(this, argTypes);
    }

    public boolean callValidImpl(List argTypes)
    {
        List l1 = formalTypes();
        List l2 = argTypes;
        Iterator i1 = l1.iterator();
        Iterator i2;
        for(i2 = l2.iterator(); i1.hasNext() && i2.hasNext();)
        {
            Type t1 = (Type)i1.next();
            Type t2 = (Type)i2.next();
            if(!ts.isImplicitCastValid(t2, t1))
                return false;
        }

        return !i1.hasNext() && !i2.hasNext();
    }

    protected ReferenceType container;
    protected Flags flags;
    protected List formalTypes;
    protected List excTypes;
}
