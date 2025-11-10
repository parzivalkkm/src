// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SubstClassType_c.java

package polyglot.ext.param.types;

import java.util.Iterator;
import java.util.List;
import polyglot.ext.jl.types.ClassType_c;
import polyglot.types.*;
import polyglot.util.Position;

// Referenced classes of package polyglot.ext.param.types:
//            SubstType, Subst, ParamTypeSystem

public class SubstClassType_c extends ClassType_c
    implements SubstType
{

    public SubstClassType_c(ParamTypeSystem ts, Position pos, ClassType base, Subst subst)
    {
        super(ts, pos);
        this.base = base;
        this.subst = subst;
    }

    public Iterator entries()
    {
        return subst.entries();
    }

    public Type base()
    {
        return base;
    }

    public Subst subst()
    {
        return subst;
    }

    public Type superType()
    {
        return subst.substType(base.superType());
    }

    public List interfaces()
    {
        return subst.substTypeList(base.interfaces());
    }

    public List fields()
    {
        return subst.substFieldList(base.fields());
    }

    public List methods()
    {
        return subst.substMethodList(base.methods());
    }

    public List constructors()
    {
        return subst.substConstructorList(base.constructors());
    }

    public List memberClasses()
    {
        return subst.substTypeList(base.memberClasses());
    }

    public ClassType outer()
    {
        return (ClassType)subst.substType(base.outer());
    }

    public polyglot.types.ClassType.Kind kind()
    {
        return base.kind();
    }

    public boolean inStaticContext()
    {
        return base.inStaticContext();
    }

    public String fullName()
    {
        return base.fullName();
    }

    public String name()
    {
        return base.name();
    }

    public Package package_()
    {
        return base.package_();
    }

    public Flags flags()
    {
        return base.flags();
    }

    public String translate(Resolver c)
    {
        return base.translate(c);
    }

    public boolean equalsImpl(TypeObject t)
    {
        if(t instanceof SubstType)
        {
            SubstType x = (SubstType)t;
            return base.equals(x.base()) && subst.equals(x.subst());
        } else
        {
            return false;
        }
    }

    public int hashCode()
    {
        return base.hashCode() ^ subst.hashCode();
    }

    public String toString()
    {
        return base.toString() + subst.toString();
    }

    protected ClassType base;
    protected Subst subst;
}
