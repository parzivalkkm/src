// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayType_c.java

package polyglot.ext.jl.types;

import java.util.*;
import polyglot.main.Options;
import polyglot.types.*;
import polyglot.util.Position;

// Referenced classes of package polyglot.ext.jl.types:
//            ReferenceType_c

public class ArrayType_c extends ReferenceType_c
    implements ArrayType
{

    protected ArrayType_c()
    {
    }

    public ArrayType_c(TypeSystem ts, Position pos, Type base)
    {
        super(ts, pos);
        this.base = base;
        methods = null;
        fields = null;
        interfaces = null;
    }

    void init()
    {
        if(methods == null)
        {
            methods = new ArrayList(1);
            methods.add(ts.methodInstance(position(), this, ts.Public(), ts.Object(), "clone", Collections.EMPTY_LIST, Collections.EMPTY_LIST));
        }
        if(fields == null)
        {
            fields = new ArrayList(2);
            fields.add(ts.fieldInstance(position(), this, ts.Public().Final(), ts.Int(), "length"));
        }
        if(interfaces == null)
        {
            interfaces = new ArrayList(2);
            interfaces.add(ts.Cloneable());
            interfaces.add(ts.Serializable());
        }
    }

    public Type base()
    {
        return base;
    }

    public ArrayType base(Type base)
    {
        if(base == this.base)
        {
            return this;
        } else
        {
            ArrayType_c n = (ArrayType_c)copy();
            n.base = base;
            return n;
        }
    }

    public Type ultimateBase()
    {
        if(base().isArray())
            return base().toArray().ultimateBase();
        else
            return base();
    }

    public int dims()
    {
        return 1 + (base().isArray() ? base().toArray().dims() : 0);
    }

    public String toString()
    {
        return base().toString() + "[]";
    }

    public String translate(Resolver c)
    {
        if(Options.global.cppBackend())
        {
            String s = "jmatch_array< " + base().translate(c);
            if(base().isReference())
                s = s + "*";
            return s + " > ";
        } else
        {
            return base().translate(c) + "[]";
        }
    }

    public boolean isCanonical()
    {
        return base().isCanonical();
    }

    public boolean isArray()
    {
        return true;
    }

    public ArrayType toArray()
    {
        return this;
    }

    public List methods()
    {
        init();
        return Collections.unmodifiableList(methods);
    }

    public List fields()
    {
        init();
        return Collections.unmodifiableList(fields);
    }

    public MethodInstance cloneMethod()
    {
        return (MethodInstance)methods().get(0);
    }

    public FieldInstance fieldNamed(String name)
    {
        FieldInstance fi = lengthField();
        return name.equals(fi.name()) ? fi : null;
    }

    public FieldInstance lengthField()
    {
        return (FieldInstance)fields().get(0);
    }

    public Type superType()
    {
        return ts.Object();
    }

    public List interfaces()
    {
        init();
        return Collections.unmodifiableList(interfaces);
    }

    public int hashCode()
    {
        return base().hashCode() << 1;
    }

    public boolean equalsImpl(TypeObject t)
    {
        if(t instanceof ArrayType)
        {
            ArrayType a = (ArrayType)t;
            return ts.equals(base(), a.base());
        } else
        {
            return false;
        }
    }

    public boolean isImplicitCastValidImpl(Type toType)
    {
        if(toType.isArray())
        {
            if(base().isPrimitive() || toType.toArray().base().isPrimitive())
                return ts.equals(base(), toType.toArray().base());
            else
                return ts.isImplicitCastValid(base(), toType.toArray().base());
        } else
        {
            return ts.isSubtype(this, toType);
        }
    }

    public boolean isCastValidImpl(Type toType)
    {
        if(!toType.isReference())
            return false;
        if(toType.isArray())
        {
            Type fromBase = base();
            Type toBase = toType.toArray().base();
            if(fromBase.isPrimitive())
                return ts.equals(toBase, fromBase);
            if(toBase.isPrimitive())
                return false;
            if(fromBase.isNull())
                return false;
            if(toBase.isNull())
                return false;
            else
                return ts.isCastValid(fromBase, toBase);
        } else
        {
            return ts.isSubtype(this, toType);
        }
    }

    protected Type base;
    protected List fields;
    protected List methods;
    protected List interfaces;
}
