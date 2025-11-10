// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassType_c.java

package polyglot.ext.jl.types;

import java.util.*;
import polyglot.main.Options;
import polyglot.types.*;
import polyglot.util.InternalCompilerError;
import polyglot.util.Position;
import polyglot.visit.Translator;

// Referenced classes of package polyglot.ext.jl.types:
//            ReferenceType_c

public abstract class ClassType_c extends ReferenceType_c
    implements ClassType
{

    protected ClassType_c()
    {
    }

    public ClassType_c(TypeSystem ts)
    {
        this(ts, null);
    }

    public ClassType_c(TypeSystem ts, Position pos)
    {
        super(ts, pos);
    }

    public abstract polyglot.types.ClassType.Kind kind();

    public abstract ClassType outer();

    public abstract String name();

    public ReferenceType container()
    {
        if(!isMember())
            throw new InternalCompilerError("Non-member classes cannot have container classes.");
        if(outer() == null)
            throw new InternalCompilerError("Nested classes must have outer classes.");
        else
            return outer();
    }

    public String fullName()
    {
        String name;
        if(isAnonymous())
        {
            if(superType() != null)
                name = "<anon subtype of " + superType().toString() + ">";
            else
                name = "<anon subtype of unknown>";
        } else
        {
            name = name();
        }
        if(isTopLevel() && package_() != null)
            return package_().fullName() + "." + name;
        if(isMember() && (container() instanceof Named))
            return ((Named)container()).fullName() + "." + name;
        else
            return name;
    }

    public boolean isTopLevel()
    {
        return kind() == ClassType.TOP_LEVEL;
    }

    public boolean isMember()
    {
        return kind() == ClassType.MEMBER;
    }

    public boolean isLocal()
    {
        return kind() == ClassType.LOCAL;
    }

    public boolean isAnonymous()
    {
        return kind() == ClassType.ANONYMOUS;
    }

    /**
     * @deprecated Method isInner is deprecated
     */

    public final boolean isInner()
    {
        return isNested();
    }

    public boolean isNested()
    {
        return kind() == ClassType.MEMBER || kind() == ClassType.LOCAL || kind() == ClassType.ANONYMOUS;
    }

    public boolean isInnerClass()
    {
        return !flags().isInterface() && isNested() && !flags().isStatic() && !inStaticContext();
    }

    public boolean isCanonical()
    {
        return true;
    }

    public boolean isClass()
    {
        return true;
    }

    public ClassType toClass()
    {
        return this;
    }

    public abstract Package package_();

    public abstract Flags flags();

    public abstract List constructors();

    public abstract List memberClasses();

    public abstract List methods();

    public abstract List fields();

    public abstract List interfaces();

    public abstract Type superType();

    public FieldInstance fieldNamed(String name)
    {
        for(Iterator i = fields().iterator(); i.hasNext();)
        {
            FieldInstance fi = (FieldInstance)i.next();
            if(fi.name().equals(name))
                return fi;
        }

        return null;
    }

    public ClassType memberClassNamed(String name)
    {
        for(Iterator i = memberClasses().iterator(); i.hasNext();)
        {
            ClassType t = (ClassType)i.next();
            if(t.name().equals(name))
                return t;
        }

        return null;
    }

    public boolean descendsFromImpl(Type ancestor)
    {
        if(!ancestor.isCanonical())
            return false;
        if(ancestor.isNull())
            return false;
        if(ts.equals(this, ancestor))
            return false;
        if(!ancestor.isReference())
            return false;
        if(ts.equals(ancestor, ts.Object()))
            return true;
        if(!flags().isInterface())
        {
            if(ts.equals(this, ts.Object()))
                return false;
            if(superType() == null)
                return false;
            if(ts.isSubtype(superType(), ancestor))
                return true;
        }
        for(Iterator i = interfaces().iterator(); i.hasNext();)
        {
            Type parentType = (Type)i.next();
            if(ts.isSubtype(parentType, ancestor))
                return true;
        }

        return false;
    }

    public boolean isThrowable()
    {
        return ts.isSubtype(this, ts.Throwable());
    }

    public boolean isUncheckedException()
    {
label0:
        {
            if(!isThrowable())
                break label0;
            Collection c = ts.uncheckedExceptions();
            Iterator i = c.iterator();
            Type t;
            do
            {
                if(!i.hasNext())
                    break label0;
                t = (Type)i.next();
            } while(!ts.isSubtype(this, t));
            return true;
        }
        return false;
    }

    public boolean isImplicitCastValidImpl(Type toType)
    {
        if(!toType.isClass())
            return false;
        else
            return ts.isSubtype(this, toType);
    }

    public boolean isCastValidImpl(Type toType)
    {
        if(!toType.isCanonical())
            return false;
        if(!toType.isReference())
            return false;
        if(toType.isArray())
            return ts.isSubtype(toType, this);
        if(!toType.isClass())
            return false;
        boolean fromInterface = flags().isInterface();
        boolean toInterface = toType.toClass().flags().isInterface();
        boolean fromFinal = flags().isFinal();
        boolean toFinal = toType.toClass().flags().isFinal();
        if(!fromInterface)
        {
            if(!toInterface)
                return ts.isSubtype(this, toType) || ts.isSubtype(toType, this);
            if(fromFinal)
                return ts.isSubtype(this, toType);
            else
                return true;
        }
        if(!toInterface && !toFinal)
            return true;
        if(toFinal)
            return ts.isSubtype(toType, this);
        else
            return true;
    }

    public final boolean isEnclosed(ClassType maybe_outer)
    {
        return ts.isEnclosed(this, maybe_outer);
    }

    public final boolean hasEnclosingInstance(ClassType encl)
    {
        return ts.hasEnclosingInstance(this, encl);
    }

    public String translate(Resolver c)
    {
        if(!isTopLevel())
            break MISSING_BLOCK_LABEL_141;
        if(package_() == null)
            return name();
        if(c == null)
            break MISSING_BLOCK_LABEL_57;
        Named x = c.find(name());
        if(ts.equals(this, x))
            return name();
        break MISSING_BLOCK_LABEL_57;
        SemanticException e;
        e;
        if(Options.global.cppBackend())
            return Translator.cScope(package_().translate(c) + "." + name());
        else
            return package_().translate(c) + "." + name();
        if(!isMember())
            break MISSING_BLOCK_LABEL_244;
        if(container().toClass().isAnonymous())
            return name();
        if(c == null)
            break MISSING_BLOCK_LABEL_208;
        e = c.find(name());
        if(ts.equals(this, e))
            return name();
        break MISSING_BLOCK_LABEL_208;
        e;
        return container().translate(c) + "." + name();
        if(isLocal())
            return name();
        else
            throw new InternalCompilerError("Cannot translate an anonymous class.");
    }

    public String toString()
    {
        if(isTopLevel())
            if(package_() != null)
                return package_().toString() + "." + name();
            else
                return name();
        if(isMember())
            return container().toString() + "." + name();
        if(isLocal())
            return name();
        if(superType() != null)
            return "<anon subtype of " + superType().toString() + ">";
        else
            return "<anon subtype of unknown>";
    }

    public boolean isEnclosedImpl(ClassType maybe_outer)
    {
        if(isTopLevel())
            return false;
        if(outer() != null)
            return outer().equals(maybe_outer) || outer().isEnclosed(maybe_outer);
        else
            throw new InternalCompilerError("Non top-level classes must have outer classes.");
    }

    public boolean hasEnclosingInstanceImpl(ClassType encl)
    {
        if(equals(encl))
            return true;
        if(!isInnerClass() || inStaticContext())
            return false;
        else
            return outer().hasEnclosingInstance(encl);
    }
}
