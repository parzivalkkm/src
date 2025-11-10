// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MethodInstance_c.java

package polyglot.ext.jl.types;

import java.util.*;
import polyglot.main.Report;
import polyglot.types.*;
import polyglot.util.CollectionUtil;
import polyglot.util.Position;

// Referenced classes of package polyglot.ext.jl.types:
//            ProcedureInstance_c, TypeSystem_c

public class MethodInstance_c extends ProcedureInstance_c
    implements MethodInstance
{

    protected MethodInstance_c()
    {
    }

    public MethodInstance_c(TypeSystem ts, Position pos, ReferenceType container, Flags flags, Type returnType, String name, List formalTypes, 
            List excTypes)
    {
        super(ts, pos, container, flags, formalTypes, excTypes);
        this.returnType = returnType;
        this.name = name;
    }

    public MethodInstance flags(Flags flags)
    {
        if(!flags.equals(this.flags))
        {
            MethodInstance_c n = (MethodInstance_c)copy();
            n.flags = flags;
            return n;
        } else
        {
            return this;
        }
    }

    public String name()
    {
        return name;
    }

    public MethodInstance name(String name)
    {
        if(name != null && !name.equals(this.name) || name == null && name != this.name)
        {
            MethodInstance_c n = (MethodInstance_c)copy();
            n.name = name;
            return n;
        } else
        {
            return this;
        }
    }

    public Type returnType()
    {
        return returnType;
    }

    public MethodInstance returnType(Type returnType)
    {
        if(this.returnType != returnType)
        {
            MethodInstance_c n = (MethodInstance_c)copy();
            n.returnType = returnType;
            return n;
        } else
        {
            return this;
        }
    }

    public MethodInstance formalTypes(List l)
    {
        if(!CollectionUtil.equals(formalTypes, l))
        {
            MethodInstance_c n = (MethodInstance_c)copy();
            n.formalTypes = new ArrayList(l);
            return n;
        } else
        {
            return this;
        }
    }

    public MethodInstance throwTypes(List l)
    {
        if(!CollectionUtil.equals(excTypes, l))
        {
            MethodInstance_c n = (MethodInstance_c)copy();
            n.excTypes = new ArrayList(l);
            return n;
        } else
        {
            return this;
        }
    }

    public MethodInstance container(ReferenceType container)
    {
        if(this.container != container)
        {
            MethodInstance_c n = (MethodInstance_c)copy();
            n.container = container;
            return n;
        } else
        {
            return this;
        }
    }

    public int hashCode()
    {
        return flags.hashCode() + name.hashCode();
    }

    public boolean equalsImpl(TypeObject o)
    {
        if(o instanceof MethodInstance)
        {
            MethodInstance i = (MethodInstance)o;
            return ts.equals(returnType, i.returnType()) && name.equals(i.name()) && super.equalsImpl(i);
        } else
        {
            return false;
        }
    }

    public String toString()
    {
        String s = designator() + " " + flags.translate() + returnType + " " + signature();
        if(!excTypes.isEmpty())
            s = s + " throws " + TypeSystem_c.listToString(excTypes);
        return s;
    }

    public String signature()
    {
        return name + "(" + TypeSystem_c.listToString(formalTypes) + ")";
    }

    public String designator()
    {
        return "method";
    }

    public final boolean isSameMethod(MethodInstance m)
    {
        return ts.isSameMethod(this, m);
    }

    public boolean isSameMethodImpl(MethodInstance m)
    {
        return name().equals(m.name()) && hasFormals(m.formalTypes());
    }

    public boolean isCanonical()
    {
        return container.isCanonical() && returnType.isCanonical() && listIsCanonical(formalTypes) && listIsCanonical(excTypes);
    }

    public final boolean methodCallValid(String name, List argTypes)
    {
        return ts.methodCallValid(this, name, argTypes);
    }

    public boolean methodCallValidImpl(String name, List argTypes)
    {
        return name().equals(name) && ts.callValid(this, argTypes);
    }

    public List overrides()
    {
        return ts.overrides(this);
    }

    public List overridesImpl()
    {
        List l = new LinkedList();
        ReferenceType sup;
        for(ReferenceType rt = container(); rt != null; rt = sup)
        {
            l.addAll(rt.methods(name, formalTypes));
            sup = null;
            if(rt.superType() != null && rt.superType().isReference())
                sup = (ReferenceType)rt.superType();
        }

        return l;
    }

    public final boolean canOverride(MethodInstance mj)
    {
        return ts.canOverride(this, mj);
    }

    public final void checkOverride(MethodInstance mj)
        throws SemanticException
    {
        ts.checkOverride(this, mj);
    }

    public final boolean canOverrideImpl(MethodInstance mj)
        throws SemanticException
    {
        throw new RuntimeException("canOverrideImpl(MethodInstance mj) should not be called.");
    }

    public boolean canOverrideImpl(MethodInstance mj, boolean quiet)
        throws SemanticException
    {
        MethodInstance mi = this;
        if(!mi.name().equals(mj.name()) || !mi.hasFormals(mj.formalTypes()))
            if(quiet)
                return false;
            else
                throw new SemanticException("Arguments are different", mi.position());
        if(!ts.equals(mi.returnType(), mj.returnType()))
        {
            if(Report.should_report("types", 3))
                Report.report(3, "return type " + mi.returnType() + " != " + mj.returnType());
            if(quiet)
                return false;
            else
                throw new SemanticException(mi.signature() + " in " + mi.container() + " cannot override " + mj.signature() + " in " + mj.container() + "; attempting to use incompatible " + "return type\n" + "found: " + mi.returnType() + "\n" + "required: " + mj.returnType(), mi.position());
        }
        if(!ts.throwsSubset(mi, mj))
        {
            if(Report.should_report("types", 3))
                Report.report(3, mi.throwTypes() + " not subset of " + mj.throwTypes());
            if(quiet)
                return false;
            else
                throw new SemanticException(mi.signature() + " in " + mi.container() + " cannot override " + mj.signature() + " in " + mj.container() + "; the throw set is not a subset of the " + "overridden method's throw set", mi.position());
        }
        if(mi.flags().moreRestrictiveThan(mj.flags()))
        {
            if(Report.should_report("types", 3))
                Report.report(3, mi.flags() + " more restrictive than " + mj.flags());
            if(quiet)
                return false;
            else
                throw new SemanticException(mi.signature() + " in " + mi.container() + " cannot override " + mj.signature() + " in " + mj.container() + "; attempting to assign weaker " + "access privileges", mi.position());
        }
        if(mi.flags().isStatic() != mj.flags().isStatic())
        {
            if(Report.should_report("types", 3))
                Report.report(3, mi.signature() + " is " + (mi.flags().isStatic() ? "" : "not") + " static but " + mj.signature() + " is " + (mj.flags().isStatic() ? "" : "not") + " static");
            if(quiet)
                return false;
            else
                throw new SemanticException(mi.signature() + " in " + mi.container() + " cannot override " + mj.signature() + " in " + mj.container() + "; overridden method is " + (mj.flags().isStatic() ? "" : "not") + "static", mi.position());
        }
        if(mi != mj && !mi.equals(mj) && mj.flags().isFinal())
        {
            if(Report.should_report("types", 3))
                Report.report(3, mj.flags() + " final");
            if(quiet)
                return false;
            else
                throw new SemanticException(mi.signature() + " in " + mi.container() + " cannot override " + mj.signature() + " in " + mj.container() + "; overridden method is final", mi.position());
        } else
        {
            return true;
        }
    }

    public List implemented()
    {
        return ts.implemented(this);
    }

    public List implementedImpl(ReferenceType rt)
    {
        if(rt == null)
            return Collections.EMPTY_LIST;
        List l = new LinkedList();
        l.addAll(rt.methods(name, formalTypes));
        Type superType = rt.superType();
        if(superType != null)
            l.addAll(implementedImpl(superType.toReference()));
        List ints = rt.interfaces();
        ReferenceType rt2;
        for(Iterator i = ints.iterator(); i.hasNext(); l.addAll(implementedImpl(rt2)))
            rt2 = (ReferenceType)i.next();

        return l;
    }

    protected String name;
    protected Type returnType;
}
