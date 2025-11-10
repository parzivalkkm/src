// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParsedClassType_c.java

package polyglot.ext.jl.types;

import java.util.LinkedList;
import java.util.List;
import polyglot.frontend.Source;
import polyglot.types.*;
import polyglot.util.*;

// Referenced classes of package polyglot.ext.jl.types:
//            ClassType_c

public class ParsedClassType_c extends ClassType_c
    implements ParsedClassType
{

    protected ParsedClassType_c()
    {
        inStaticContext = false;
    }

    public ParsedClassType_c(TypeSystem ts, LazyClassInitializer init, Source fromSource)
    {
        super(ts);
        inStaticContext = false;
        this.init = init;
        this.fromSource = fromSource;
        if(init == null)
            throw new InternalCompilerError("Null lazy class initializer");
        else
            return;
    }

    public Source fromSource()
    {
        return fromSource;
    }

    public polyglot.types.ClassType.Kind kind()
    {
        return kind;
    }

    public void inStaticContext(boolean inStaticContext)
    {
        this.inStaticContext = inStaticContext;
    }

    public boolean inStaticContext()
    {
        return inStaticContext;
    }

    public ClassType outer()
    {
        if(isTopLevel())
            return null;
        if(outer == null)
            throw new InternalCompilerError("Nested classes must have outer classes.");
        else
            return outer;
    }

    public String name()
    {
        if(isAnonymous())
            throw new InternalCompilerError("Anonymous classes cannot have names.");
        if(name == null)
            throw new InternalCompilerError("Non-anonymous classes must have names.");
        else
            return name;
    }

    public Type superType()
    {
        return superType;
    }

    public Package package_()
    {
        return package_;
    }

    public Flags flags()
    {
        if(isAnonymous())
            return Flags.NONE;
        else
            return flags;
    }

    protected boolean initialized()
    {
        return methods != null && constructors != null && fields != null && memberClasses != null && interfaces != null;
    }

    protected void freeInit()
    {
        if(initialized())
            init = null;
        else
        if(init == null)
            throw new InternalCompilerError("Null lazy class initializer");
    }

    public void flags(Flags flags)
    {
        this.flags = flags;
    }

    public void kind(polyglot.types.ClassType.Kind kind)
    {
        this.kind = kind;
    }

    public void outer(ClassType outer)
    {
        if(isTopLevel())
        {
            throw new InternalCompilerError("Top-level classes cannot have outer classes.");
        } else
        {
            this.outer = outer;
            return;
        }
    }

    public void name(String name)
    {
        if(isAnonymous())
        {
            throw new InternalCompilerError("Anonymous classes cannot have names.");
        } else
        {
            this.name = name;
            return;
        }
    }

    public void position(Position pos)
    {
        position = pos;
    }

    public void package_(Package p)
    {
        package_ = p;
    }

    public void superType(Type t)
    {
        superType = t;
    }

    public void addInterface(Type t)
    {
        interfaces().add(t);
    }

    public void addMethod(MethodInstance mi)
    {
        methods().add(mi);
    }

    public void addConstructor(ConstructorInstance ci)
    {
        constructors().add(ci);
    }

    public void addField(FieldInstance fi)
    {
        fields().add(fi);
    }

    public void addMemberClass(ClassType t)
    {
        memberClasses().add(t);
    }

    public List constructors()
    {
        if(constructors == null)
        {
            constructors = new TypedList(new LinkedList(), polyglot.types.ConstructorInstance.class, false);
            init.initConstructors(this);
            freeInit();
        }
        return constructors;
    }

    public List memberClasses()
    {
        if(memberClasses == null)
        {
            memberClasses = new TypedList(new LinkedList(), polyglot.types.Type.class, false);
            init.initMemberClasses(this);
            freeInit();
        }
        return memberClasses;
    }

    public List methods()
    {
        if(methods == null)
        {
            methods = new TypedList(new LinkedList(), polyglot.types.MethodInstance.class, false);
            init.initMethods(this);
            freeInit();
        }
        return methods;
    }

    public List fields()
    {
        if(fields == null)
        {
            fields = new TypedList(new LinkedList(), polyglot.types.FieldInstance.class, false);
            init.initFields(this);
            freeInit();
        }
        return fields;
    }

    public List interfaces()
    {
        if(interfaces == null)
        {
            interfaces = new TypedList(new LinkedList(), polyglot.types.Type.class, false);
            init.initInterfaces(this);
            freeInit();
        }
        return interfaces;
    }

    protected transient LazyClassInitializer init;
    protected transient Source fromSource;
    protected Type superType;
    protected List interfaces;
    protected List methods;
    protected List fields;
    protected List constructors;
    protected List memberClasses;
    protected Package package_;
    protected Flags flags;
    protected polyglot.types.ClassType.Kind kind;
    protected String name;
    protected ClassType outer;
    protected boolean inStaticContext;
}
