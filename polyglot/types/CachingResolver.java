// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CachingResolver.java

package polyglot.types;

import java.util.*;
import polyglot.frontend.ExtensionInfo;
import polyglot.main.Report;
import polyglot.util.CollectionUtil;
import polyglot.util.StringUtil;

// Referenced classes of package polyglot.types:
//            NoClassException, Named, ClassType, ParsedClassType, 
//            Type, SemanticException, TopLevelResolver, Package

public class CachingResolver
    implements TopLevelResolver
{

    public CachingResolver(TopLevelResolver inner, ExtensionInfo extInfo)
    {
        this.inner = inner;
        cache = new HashMap();
        packageCache = new HashMap();
        this.extInfo = extInfo;
    }

    public TopLevelResolver inner()
    {
        return inner;
    }

    public String toString()
    {
        return "(cache " + inner.toString() + ")";
    }

    public boolean packageExists(String name)
    {
        Boolean b = (Boolean)packageCache.get(name);
        if(b != null)
            return b.booleanValue();
        String prefix = StringUtil.getPackageComponent(name);
        if(packageCache.get(prefix) == Boolean.FALSE)
        {
            packageCache.put(name, Boolean.FALSE);
            return false;
        }
        boolean exists = inner.packageExists(name);
        if(exists)
        {
            packageCache.put(name, Boolean.TRUE);
            do
            {
                packageCache.put(prefix, Boolean.TRUE);
                prefix = StringUtil.getPackageComponent(prefix);
            } while(!prefix.equals(""));
        } else
        {
            packageCache.put(name, Boolean.FALSE);
        }
        return exists;
    }

    protected void cachePackage(Package p)
    {
        if(p != null)
        {
            packageCache.put(p.fullName(), Boolean.TRUE);
            cachePackage(p.prefix());
        }
    }

    public Named find(String name)
        throws SemanticException
    {
        if(Report.should_report(TOPICS, 2))
            Report.report(2, "CachingResolver: find: " + name);
        Object o = cache.get(name);
        if(o == NOT_FOUND)
            throw new NoClassException(name);
        Named q = (Named)o;
        if(q == null)
        {
            if(Report.should_report(TOPICS, 3))
                Report.report(3, "CachingResolver: not cached: " + name);
            try
            {
                q = inner.find(name);
            }
            catch(NoClassException e)
            {
                cache.put(name, NOT_FOUND);
                throw e;
            }
            if(q instanceof ClassType)
            {
                Package p = ((ClassType)q).package_();
                cachePackage(p);
            }
            addNamed(name, q);
            if(Report.should_report(TOPICS, 3))
                Report.report(3, "CachingResolver: loaded: " + name);
        } else
        if(Report.should_report(TOPICS, 3))
            Report.report(3, "CachingResolver: cached: " + name);
        if(q instanceof ParsedClassType)
            extInfo.addDependencyToCurrentJob(((ParsedClassType)q).fromSource());
        return q;
    }

    public Type checkType(String name)
    {
        return (Type)check(name);
    }

    public Named check(String name)
    {
        Object o = cache.get(name);
        if(o == NOT_FOUND)
            return null;
        else
            return (Named)cache.get(name);
    }

    public void install(String name, Named q)
    {
        cache.put(name, q);
    }

    public void addNamed(String name, Named q)
        throws SemanticException
    {
        install(name, q);
        if((q instanceof Type) && packageExists(name))
            throw new SemanticException("Type \"" + name + "\" clashes with package of the same name.", q.position());
        else
            return;
    }

    TopLevelResolver inner;
    Map cache;
    Map packageCache;
    ExtensionInfo extInfo;
    static Object NOT_FOUND = new Object();
    private static final Collection TOPICS = CollectionUtil.list("types", "resolver");

}
