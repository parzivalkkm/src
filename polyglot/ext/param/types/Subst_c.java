// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Subst_c.java

package polyglot.ext.param.types;

import java.io.*;
import java.util.*;
import polyglot.main.Report;
import polyglot.types.*;
import polyglot.util.*;

// Referenced classes of package polyglot.ext.param.types:
//            SubstType, SubstClassType_c, Subst, ParamTypeSystem, 
//            PClass, MuPClass

public class Subst_c
    implements Subst
{
    public class ConstructorXform
        implements Transformation
    {

        public Object transform(Object o)
        {
            if(!(o instanceof ConstructorInstance))
                throw new InternalCompilerError(o + " is not a constructor.");
            else
                return substConstructor((ConstructorInstance)o);
        }

        public ConstructorXform()
        {
        }
    }

    public class MethodXform
        implements Transformation
    {

        public Object transform(Object o)
        {
            if(!(o instanceof MethodInstance))
                throw new InternalCompilerError(o + " is not a method.");
            else
                return substMethod((MethodInstance)o);
        }

        public MethodXform()
        {
        }
    }

    public class FieldXform
        implements Transformation
    {

        public Object transform(Object o)
        {
            if(!(o instanceof FieldInstance))
                throw new InternalCompilerError(o + " is not a field.");
            else
                return substField((FieldInstance)o);
        }

        public FieldXform()
        {
        }
    }

    public class TypeXform
        implements Transformation
    {

        public Object transform(Object o)
        {
            if(!(o instanceof Type))
                throw new InternalCompilerError(o + " is not a type.");
            else
                return substType((Type)o);
        }

        public TypeXform()
        {
        }
    }


    public Subst_c(ParamTypeSystem ts, Map subst, Map cache)
    {
        this.ts = ts;
        this.subst = subst;
        this.cache = new HashMap();
        this.cache.putAll(cache);
    }

    public ParamTypeSystem typeSystem()
    {
        return ts;
    }

    public Iterator entries()
    {
        return substitutions().entrySet().iterator();
    }

    public Map substitutions()
    {
        return Collections.unmodifiableMap(subst);
    }

    protected Type uncachedSubstType(Type t)
    {
        if(t.isArray())
        {
            ArrayType at = t.toArray();
            return at.base(substType(at.base()));
        }
        if(t instanceof SubstType)
        {
            Type tbase = ((SubstType)t).base();
            Map tsubst = ((SubstType)t).subst().substitutions();
            Map newSubst = new HashMap();
            Object formal;
            Object actual;
            for(Iterator i = tsubst.entrySet().iterator(); i.hasNext(); newSubst.put(formal, substSubstValue(actual)))
            {
                java.util.Map.Entry e = (java.util.Map.Entry)i.next();
                formal = e.getKey();
                actual = e.getValue();
            }

            newSubst.putAll(subst);
            return ts.subst(tbase, newSubst, cache);
        }
        if(t instanceof ClassType)
            return substClassType((ClassType)t);
        else
            return t;
    }

    protected Object substSubstValue(Object value)
    {
        return value;
    }

    public ClassType substClassType(ClassType t)
    {
        return new SubstClassType_c(ts, t.position(), t, this);
    }

    public Type substType(Type t)
    {
        if(t == null || t == this)
            return t;
        Type cached = (Type)cache.get(t);
        if(cached == null)
        {
            cached = uncachedSubstType(t);
            cache.put(t, cached);
            if(Report.should_report("subst", 2))
                Report.report(2, "substType(" + t + ": " + t.getClass().getName() + ") = " + cached + ": " + cached.getClass().getName());
        }
        return cached;
    }

    public PClass substPClass(PClass pclazz)
    {
        MuPClass newPclazz = ts.mutablePClass(pclazz.position());
        newPclazz.formals(pclazz.formals());
        newPclazz.clazz((ClassType)substType(pclazz.clazz()));
        return newPclazz;
    }

    public FieldInstance substField(FieldInstance fi)
    {
        ReferenceType ct = (ReferenceType)substType(fi.container());
        Type t = substType(fi.type());
        return fi.type(t).container(ct);
    }

    public MethodInstance substMethod(MethodInstance mi)
    {
        ReferenceType ct = (ReferenceType)substType(mi.container());
        Type rt = substType(mi.returnType());
        List formalTypes = mi.formalTypes();
        formalTypes = substTypeList(formalTypes);
        List throwTypes = mi.throwTypes();
        throwTypes = substTypeList(throwTypes);
        return mi.returnType(rt).formalTypes(formalTypes).throwTypes(throwTypes).container(ct);
    }

    public ConstructorInstance substConstructor(ConstructorInstance ci)
    {
        ClassType ct = (ClassType)substType(ci.container());
        List formalTypes = ci.formalTypes();
        formalTypes = substTypeList(formalTypes);
        List throwTypes = ci.throwTypes();
        throwTypes = substTypeList(throwTypes);
        return ci.formalTypes(formalTypes).throwTypes(throwTypes).container(ct);
    }

    public List substTypeList(List list)
    {
        return new CachingTransformingList(list, new TypeXform());
    }

    public List substMethodList(List list)
    {
        return new CachingTransformingList(list, new MethodXform());
    }

    public List substConstructorList(List list)
    {
        return new CachingTransformingList(list, new ConstructorXform());
    }

    public List substFieldList(List list)
    {
        return new CachingTransformingList(list, new FieldXform());
    }

    public boolean equals(Object o)
    {
        if(o instanceof Subst)
            return subst.equals(((Subst)o).substitutions());
        else
            return false;
    }

    public int hashCode()
    {
        return subst.hashCode();
    }

    public String toString()
    {
        String str = "[";
        Iterator iter = subst.keySet().iterator();
        do
        {
            if(!iter.hasNext())
                break;
            Object key = iter.next();
            str = str + "<" + key + ": " + subst.get(key) + ">";
            if(iter.hasNext())
                str = str + ", ";
        } while(true);
        return str + "]";
    }

    private void writeObject(ObjectOutputStream out)
        throws IOException
    {
        out.defaultWriteObject();
    }

    private void readObject(ObjectInputStream in)
        throws IOException, ClassNotFoundException
    {
        if(in instanceof TypeInputStream)
            ts = (ParamTypeSystem)((TypeInputStream)in).getTypeSystem();
        cache = new HashMap();
        in.defaultReadObject();
    }

    protected Map subst;
    protected transient Map cache;
    protected transient ParamTypeSystem ts;
}
