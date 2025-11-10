// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ReferenceType_c.java

package polyglot.ext.jl.types;

import java.util.*;
import polyglot.types.*;
import polyglot.util.Position;

// Referenced classes of package polyglot.ext.jl.types:
//            Type_c

public abstract class ReferenceType_c extends Type_c
    implements ReferenceType
{

    protected ReferenceType_c()
    {
    }

    public ReferenceType_c(TypeSystem ts)
    {
        this(ts, null);
    }

    public ReferenceType_c(TypeSystem ts, Position pos)
    {
        super(ts, pos);
    }

    public boolean isReference()
    {
        return true;
    }

    public ReferenceType toReference()
    {
        return this;
    }

    public abstract List methods();

    public abstract List fields();

    public abstract Type superType();

    public abstract List interfaces();

    public final boolean hasMethod(MethodInstance mi)
    {
        return ts.hasMethod(this, mi);
    }

    public boolean hasMethodImpl(MethodInstance mi)
    {
        for(Iterator j = methods().iterator(); j.hasNext();)
        {
            MethodInstance mj = (MethodInstance)j.next();
            if(ts.isSameMethod(mi, mj))
                return true;
        }

        return false;
    }

    public boolean descendsFromImpl(Type ancestor)
    {
        if(!ancestor.isCanonical())
            return false;
        if(ancestor.isNull())
            return false;
        if(ts.equals(this, ancestor))
            return false;
        if(!ancestor.isReference())
            return false;
        if(ts.equals(ancestor, ts.Object()))
            return true;
        for(Iterator i = interfaces().iterator(); i.hasNext();)
        {
            Type parentType = (Type)i.next();
            if(ts.isSubtype(parentType, ancestor))
                return true;
        }

        return false;
    }

    public boolean isImplicitCastValidImpl(Type toType)
    {
        return ts.isSubtype(this, toType);
    }

    public List methodsNamed(String name)
    {
        List l = new LinkedList();
        Iterator i = methods().iterator();
        do
        {
            if(!i.hasNext())
                break;
            MethodInstance mi = (MethodInstance)i.next();
            if(mi.name().equals(name))
                l.add(mi);
        } while(true);
        return l;
    }

    public List methods(String name, List argTypes)
    {
        List l = new LinkedList();
        Iterator i = methodsNamed(name).iterator();
        do
        {
            if(!i.hasNext())
                break;
            MethodInstance mi = (MethodInstance)i.next();
            if(mi.hasFormals(argTypes))
                l.add(mi);
        } while(true);
        return l;
    }

    public boolean isCastValidImpl(Type toType)
    {
        if(!toType.isReference())
            return false;
        else
            return ts.isSubtype(this, toType) || ts.isSubtype(toType, this);
    }
}
