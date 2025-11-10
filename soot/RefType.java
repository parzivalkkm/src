// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   RefType.java

package soot;

import com.google.common.base.Optional;
import java.util.ArrayDeque;
import soot.dotnet.types.DotnetBasicTypes;
import soot.options.Options;
import soot.util.Switch;

// Referenced classes of package soot:
//            RefLikeType, TypeSwitch, SootClass, JavaBasicTypes, 
//            Type, Scene, ModuleUtil, G, 
//            ModuleRefType, SootResolver, UnknownType, Singletons, 
//            AnySubType

public class RefType extends RefLikeType
    implements Comparable
{

    public RefType(Singletons.Global g)
    {
        className = "";
    }

    protected RefType(String className)
    {
        if(!className.isEmpty())
        {
            if(className.charAt(0) == '[')
                throw new RuntimeException((new StringBuilder()).append("Attempt to create RefType whose name starts with [ --> ").append(className).toString());
            if(className.indexOf('/') >= 0)
                throw new RuntimeException((new StringBuilder()).append("Attempt to create RefType containing a / --> ").append(className).toString());
            if(className.indexOf(';') >= 0)
                throw new RuntimeException((new StringBuilder()).append("Attempt to create RefType containing a ; --> ").append(className).toString());
        }
        this.className = className;
    }

    public static RefType v()
    {
        if(ModuleUtil.module_mode())
            return G.v().soot_ModuleRefType();
        else
            return G.v().soot_RefType();
    }

    public static RefType v(String className)
    {
        if(ModuleUtil.module_mode())
            return ModuleRefType.v(className);
        else
            return Scene.v().getOrAddRefType(className);
    }

    public static RefType v(SootClass c)
    {
        if(ModuleUtil.module_mode())
            return ModuleRefType.v(c.getName(), Optional.fromNullable(c.moduleName));
        else
            return v(c.getName());
    }

    public String getClassName()
    {
        return className;
    }

    public int compareTo(RefType t)
    {
        return toString().compareTo(t.toString());
    }

    public SootClass getSootClass()
    {
        if(sootClass == null)
            sootClass = SootResolver.v().makeClassRef(className);
        return sootClass;
    }

    public boolean hasSootClass()
    {
        return sootClass != null;
    }

    public void setClassName(String className)
    {
        this.className = className;
    }

    public void setSootClass(SootClass sootClass)
    {
        this.sootClass = sootClass;
    }

    public boolean equals(Object t)
    {
        return (t instanceof RefType) && className.equals(((RefType)t).className);
    }

    public String toString()
    {
        return className;
    }

    public String toQuotedString()
    {
        return Scene.v().quotedNameOf(className);
    }

    public int hashCode()
    {
        return className.hashCode();
    }

    public void apply(Switch sw)
    {
        ((TypeSwitch)sw).caseRefType(this);
    }

    public Type merge(Type other, Scene cm)
    {
        if(other.equals(UnknownType.v()) || equals(other))
            return this;
        if(!(other instanceof RefType))
            throw new RuntimeException((new StringBuilder()).append("illegal type merge: ").append(this).append(" and ").append(other).toString());
        SootClass javalangObject = cm.getObjectType().getSootClass();
        ArrayDeque thisHierarchy = new ArrayDeque();
        ArrayDeque otherHierarchy = new ArrayDeque();
        SootClass sc = cm.getSootClass(className);
        do
        {
            if(sc == null)
                break;
            thisHierarchy.addFirst(sc);
            if(sc == javalangObject)
                break;
            sc = sc.getSuperclassUnsafe();
            if(sc == null)
                sc = javalangObject;
        } while(true);
        sc = cm.getSootClass(((RefType)other).className);
        do
        {
            if(sc == null)
                break;
            otherHierarchy.addFirst(sc);
            if(sc == javalangObject)
                break;
            sc = sc.getSuperclassUnsafe();
            if(sc == null)
                sc = javalangObject;
        } while(true);
        SootClass commonClass = null;
        for(; !otherHierarchy.isEmpty() && !thisHierarchy.isEmpty() && otherHierarchy.getFirst() == thisHierarchy.getFirst(); thisHierarchy.removeFirst())
            commonClass = (SootClass)otherHierarchy.removeFirst();

        if(commonClass == null)
            throw new RuntimeException((new StringBuilder()).append("Could not find a common superclass for ").append(this).append(" and ").append(other).toString());
        else
            return commonClass.getType();
    }

    public Type getArrayElementType()
    {
        if(Options.v().src_prec() == 7 && ("System.Object".equals(className) || "System.ICloneable".equals(className)))
            return Scene.v().getObjectType();
        if("java.lang.Object".equals(className) || "java.io.Serializable".equals(className) || "java.io.Clonable".equals(className))
            return Scene.v().getObjectType();
        else
            throw new RuntimeException("Attempt to get array base type of a non-array");
    }

    public AnySubType getAnySubType()
    {
        return anySubType;
    }

    public void setAnySubType(AnySubType anySubType)
    {
        this.anySubType = anySubType;
    }

    public boolean isAllowedInFinalCode()
    {
        return true;
    }

    public volatile int compareTo(Object obj)
    {
        return compareTo((RefType)obj);
    }

    private String className;
    private AnySubType anySubType;
    protected volatile SootClass sootClass;
}
