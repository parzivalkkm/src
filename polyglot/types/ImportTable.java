// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImportTable.java

package polyglot.types;

import java.util.*;
import polyglot.main.Report;
import polyglot.util.*;

// Referenced classes of package polyglot.types:
//            ClassResolver, Named, NoClassException, SemanticException, 
//            ClassType, Type, Package, TypeSystem, 
//            Resolver, Flags

public class ImportTable extends ClassResolver
{

    public ImportTable(TypeSystem ts, Resolver base, Package pkg)
    {
        this(ts, base, pkg, null);
    }

    public ImportTable(TypeSystem ts, Resolver base, Package pkg, String src)
    {
        resolver = base;
        this.ts = ts;
        sourceName = src;
        sourcePos = src == null ? null : new Position(src);
        this.pkg = pkg;
        map = new HashMap();
        packageImports = new ArrayList();
        lazyImports = new ArrayList();
        classImports = new ArrayList();
    }

    public Package package_()
    {
        return pkg;
    }

    public void addClassImport(String className)
    {
        if(Report.should_report(TOPICS, 2))
            Report.report(2, this + ": lazy import " + className);
        lazyImports.add(className);
        classImports.add(className);
    }

    public void addPackageImport(String pkgName)
    {
        if(pkg != null && pkg.fullName().equals(pkgName) || ts.defaultPackageImports().contains(pkgName) || packageImports.contains(pkgName))
        {
            return;
        } else
        {
            packageImports.add(pkgName);
            return;
        }
    }

    public List packageImports()
    {
        return packageImports;
    }

    public List classImports()
    {
        return classImports;
    }

    public String sourceName()
    {
        return sourceName;
    }

    protected Named cachedFind(String name)
        throws SemanticException
    {
        Object res = map.get(name);
        if(res != null)
        {
            return (Named)res;
        } else
        {
            Named t = resolver.find(name);
            map.put(name, t);
            return t;
        }
    }

    public Named find(String name)
        throws SemanticException
    {
        if(Report.should_report(TOPICS, 2))
            Report.report(2, this + ".find(" + name + ")");
        lazyImport();
        if(!StringUtil.isNameShort(name))
            return resolver.find(name);
        Object res = map.get(name);
        if(res != null)
            if(res == NOT_FOUND)
                throw new NoClassException(name, sourcePos);
            else
                return (Named)res;
        Named n;
        if(pkg == null)
            break MISSING_BLOCK_LABEL_186;
        n = findInPkg(name, pkg.fullName());
        if(n == null)
            break MISSING_BLOCK_LABEL_186;
        if(Report.should_report(TOPICS, 3))
            Report.report(3, this + ".find(" + name + "): found in current package");
        map.put(name, n);
        return n;
        Named resolved;
        List imports = new ArrayList(packageImports.size() + 5);
        imports.addAll(ts.defaultPackageImports());
        imports.addAll(packageImports);
        resolved = null;
        Iterator iter = imports.iterator();
        do
        {
            if(!iter.hasNext())
                break;
            String pkgName = (String)iter.next();
            Named n = findInPkg(name, pkgName);
            if(n != null)
                if(resolved == null)
                    resolved = n;
                else
                    throw new SemanticException("Reference to \"" + name + "\" is ambiguous; both " + resolved.fullName() + " and " + n.fullName() + " match.");
        } while(true);
        if(resolved == null)
        {
            resolved = resolver.find(name);
            if(!isVisibleFrom(resolved, ""))
                throw new NoClassException(name, sourcePos);
        }
        if(Report.should_report(TOPICS, 3))
            Report.report(3, this + ".find(" + name + "): found as " + resolved.fullName());
        map.put(name, resolved);
        return resolved;
        NoClassException e;
        e;
        if(Report.should_report(TOPICS, 3))
            Report.report(3, this + ".find(" + name + "): didn't find it");
        map.put(name, NOT_FOUND);
        throw e;
    }

    protected Named findInPkg(String name, String pkgName)
        throws SemanticException
    {
        String fullName = pkgName + "." + name;
        Named n;
        n = resolver.find(pkgName);
        if(!(n instanceof ClassType))
            break MISSING_BLOCK_LABEL_74;
        n = ts.classContextResolver((ClassType)n).find(name);
        return n;
        NoClassException ex;
        ex;
        ex = resolver.find(fullName);
        if(isVisibleFrom(ex, pkgName))
            return ex;
        break MISSING_BLOCK_LABEL_104;
        ex;
        return null;
    }

    protected boolean isVisibleFrom(Named n, String pkgName)
    {
        boolean isVisible = false;
        boolean inSamePackage = pkg != null && pkg.fullName().equals(pkgName) || pkg == null && pkgName.equals("");
        if(n instanceof Type)
        {
            Type t = (Type)n;
            isVisible = !t.isClass() || t.toClass().flags().isPublic() || inSamePackage;
        } else
        {
            isVisible = true;
        }
        return isVisible;
    }

    protected void lazyImport()
        throws SemanticException
    {
        int i;
        if(lazyImports.isEmpty())
            return;
        i = 0;
_L4:
        String longName;
        if(i >= lazyImports.size())
            break; /* Loop/switch isn't completed */
        longName = (String)lazyImports.get(i);
        if(Report.should_report(TOPICS, 2))
            Report.report(2, this + ": import " + longName);
        StringTokenizer st;
        StringBuffer name;
        Named t;
        st = new StringTokenizer(longName, ".");
        name = new StringBuffer();
        t = null;
_L2:
        if(!st.hasMoreTokens())
            break; /* Loop/switch isn't completed */
        String s = st.nextToken();
        name.append(s);
        t = cachedFind(name.toString());
        if(!st.hasMoreTokens())
            break; /* Loop/switch isn't completed */
        try
        {
            if(t instanceof ClassType)
            {
                ClassType ct = (ClassType)t;
                while(st.hasMoreTokens()) 
                {
                    String n = st.nextToken();
                    t = ct = ts.findMemberClass(ct, n);
                    map.put(n, ct);
                }
            } else
            {
                throw new InternalCompilerError("Qualified type \"" + t + "\" is not a class type.", sourcePos);
            }
        }
        catch(SemanticException e)
        {
            if(!st.hasMoreTokens())
                throw e;
            name.append(".");
        }
        if(true) goto _L2; else goto _L1
_L1:
        String shortName = StringUtil.getShortNameComponent(longName);
        if(Report.should_report(TOPICS, 2))
            Report.report(2, this + ": import " + shortName + " as " + t);
        if(map.containsKey(shortName))
        {
            Named s = (Named)map.get(shortName);
            if(!ts.equals(s, t))
                throw new SemanticException("Class " + shortName + " already defined as " + map.get(shortName), sourcePos);
        }
        map.put(shortName, t);
        break MISSING_BLOCK_LABEL_459;
        SemanticException e;
        e;
        if(e.position == null)
            e.position = sourcePos;
        throw e;
        i++;
        if(true) goto _L4; else goto _L3
_L3:
        lazyImports = new ArrayList();
        return;
    }

    public String toString()
    {
        if(sourceName != null)
            return "(import " + sourceName + ")";
        else
            return "(import)";
    }

    protected TypeSystem ts;
    protected Resolver resolver;
    protected List packageImports;
    protected Map map;
    protected List lazyImports;
    protected List classImports;
    protected String sourceName;
    protected Position sourcePos;
    protected Package pkg;
    private static final Object NOT_FOUND = "NOT FOUND";
    private static final Collection TOPICS = CollectionUtil.list("types", "resolver", "imports");

}
