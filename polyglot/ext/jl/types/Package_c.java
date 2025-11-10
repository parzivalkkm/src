// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Package_c.java

package polyglot.ext.jl.types;

import polyglot.types.*;

// Referenced classes of package polyglot.ext.jl.types:
//            TypeObject_c

public class Package_c extends TypeObject_c
    implements Package
{

    protected Package_c()
    {
        fullname = null;
    }

    public Package_c(TypeSystem ts)
    {
        this(ts, null, null);
    }

    public Package_c(TypeSystem ts, String name)
    {
        this(ts, null, name);
    }

    public Package_c(TypeSystem ts, Package prefix, String name)
    {
        super(ts);
        fullname = null;
        this.prefix = prefix;
        this.name = name;
    }

    public boolean isType()
    {
        return false;
    }

    public boolean isPackage()
    {
        return true;
    }

    public Type toType()
    {
        return null;
    }

    public Package toPackage()
    {
        return this;
    }

    public Package prefix()
    {
        return prefix;
    }

    public String name()
    {
        return name;
    }

    public String translate(Resolver c)
    {
        if(prefix() == null)
            return name();
        else
            return prefix().translate(c) + "." + name();
    }

    public String fullName()
    {
        if(fullname == null)
            fullname = prefix() != null ? prefix().fullName() + "." + name : name;
        return fullname;
    }

    public String toString()
    {
        return prefix() != null ? prefix().toString() + "." + name : name;
    }

    public int hashCode()
    {
        return name.hashCode();
    }

    public boolean equalsImpl(TypeObject o)
    {
        if(o instanceof Package)
        {
            Package p = (Package)o;
            if(p == null)
                return false;
            if(prefix() == null)
                return p.prefix() == null && name().equals(p.name());
            else
                return prefix().equals(p.prefix()) && name().equals(p.name());
        } else
        {
            return false;
        }
    }

    public boolean isCanonical()
    {
        return true;
    }

    protected Package prefix;
    protected String name;
    protected String fullname;
}
