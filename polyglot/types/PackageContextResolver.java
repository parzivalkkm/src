// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PackageContextResolver.java

package polyglot.types;

import polyglot.util.InternalCompilerError;
import polyglot.util.StringUtil;

// Referenced classes of package polyglot.types:
//            NoClassException, Resolver, SemanticException, TypeSystem, 
//            Package, Named

public class PackageContextResolver
    implements Resolver
{

    public PackageContextResolver(TypeSystem ts, Package p, Resolver cr)
    {
        this.ts = ts;
        this.p = p;
        this.cr = cr;
    }

    public Package package_()
    {
        return p;
    }

    public Resolver outer()
    {
        return cr;
    }

    public Named find(String name)
        throws SemanticException
    {
        if(!StringUtil.isNameShort(name))
            throw new InternalCompilerError("Cannot lookup qualified name " + name);
        if(cr == null)
            return ts.createPackage(p, name);
        return cr.find(p.fullName() + "." + name);
        NoClassException e;
        e;
        if(!e.getClassName().equals(p.fullName() + "." + name))
            throw e;
        else
            return ts.createPackage(p, name);
    }

    public String toString()
    {
        return "(package-context " + p.toString() + ")";
    }

    protected Package p;
    protected TypeSystem ts;
    protected Resolver cr;
}
