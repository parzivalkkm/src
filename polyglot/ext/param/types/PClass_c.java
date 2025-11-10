// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PClass_c.java

package polyglot.ext.param.types;

import java.util.Iterator;
import java.util.List;
import polyglot.ext.jl.types.TypeObject_c;
import polyglot.types.*;
import polyglot.util.Position;

// Referenced classes of package polyglot.ext.param.types:
//            ParamTypeSystem, Param, PClass

public abstract class PClass_c extends TypeObject_c
    implements PClass
{

    protected PClass_c()
    {
    }

    public PClass_c(TypeSystem ts)
    {
        this(ts, null);
    }

    public PClass_c(TypeSystem ts, Position pos)
    {
        super(ts, pos);
    }

    public ClassType instantiate(Position pos, List actuals)
        throws SemanticException
    {
        ParamTypeSystem pts = (ParamTypeSystem)typeSystem();
        return pts.instantiate(pos, this, actuals);
    }

    public boolean isCanonical()
    {
        if(!clazz().isCanonical())
            return false;
        for(Iterator i = formals().iterator(); i.hasNext();)
        {
            Param p = (Param)i.next();
            if(!p.isCanonical())
                return false;
        }

        return true;
    }

    public String name()
    {
        return clazz().name();
    }

    public String fullName()
    {
        return clazz().fullName();
    }

    public Package package_()
    {
        return clazz().package_();
    }
}
