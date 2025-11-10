// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SootField.java

package soot;

import soot.jimple.paddle.PaddleField;
import soot.jimple.spark.pag.SparkField;
import soot.options.Options;
import soot.tagkit.AbstractHost;
import soot.util.Numberable;
import soot.util.Numberer;

// Referenced classes of package soot:
//            RefLikeType, ClassMember, Type, Scene, 
//            SootClass, Modifier, SootFieldRef

public class SootField extends AbstractHost
    implements ClassMember, SparkField, Numberable, PaddleField
{

    public SootField(String name, Type type, int modifiers)
    {
        isDeclared = false;
        isPhantom = false;
        number = 0;
        if(name == null || type == null)
        {
            throw new RuntimeException("A SootField cannot have a null name or type.");
        } else
        {
            this.name = name;
            this.type = type;
            this.modifiers = modifiers;
            return;
        }
    }

    public SootField(String name, Type type)
    {
        this(name, type, 0);
    }

    public int equivHashCode()
    {
        return type.hashCode() * 101 + modifiers * 17 + name.hashCode();
    }

    public String getSignature()
    {
        if(sig == null)
            synchronized(this)
            {
                if(sig == null)
                    sig = getSignature(getDeclaringClass(), getSubSignature());
            }
        return sig;
    }

    public static String getSignature(SootClass cl, String name, Type type)
    {
        return getSignature(cl, getSubSignature(name, type));
    }

    public static String getSignature(SootClass cl, String subSignature)
    {
        StringBuilder buffer = new StringBuilder();
        buffer.append('<').append(Scene.v().quotedNameOf(cl.getName())).append(": ");
        buffer.append(subSignature).append('>');
        return buffer.toString();
    }

    public String getSubSignature()
    {
        if(subSig == null)
            synchronized(this)
            {
                if(subSig == null)
                    subSig = getSubSignature(getName(), getType());
            }
        return subSig;
    }

    protected static String getSubSignature(String name, Type type)
    {
        StringBuilder buffer = new StringBuilder();
        buffer.append(type.toQuotedString()).append(' ').append(Scene.v().quotedNameOf(name));
        return buffer.toString();
    }

    public SootClass getDeclaringClass()
    {
        if(!isDeclared)
            throw new RuntimeException((new StringBuilder()).append("not declared: ").append(getName()).append(" ").append(getType()).toString());
        else
            return declaringClass;
    }

    public synchronized void setDeclaringClass(SootClass sc)
    {
        if(sc != null && (type instanceof RefLikeType))
            Scene.v().getFieldNumberer().add(this);
        declaringClass = sc;
        sig = null;
    }

    public boolean isPhantom()
    {
        return isPhantom;
    }

    public void setPhantom(boolean value)
    {
        if(value)
        {
            if(!Scene.v().allowsPhantomRefs())
                throw new RuntimeException("Phantom refs not allowed");
            if(!Options.v().allow_phantom_elms() && declaringClass != null && !declaringClass.isPhantom())
                throw new RuntimeException("Declaring class would have to be phantom");
        }
        isPhantom = value;
    }

    public boolean isDeclared()
    {
        return isDeclared;
    }

    public void setDeclared(boolean isDeclared)
    {
        this.isDeclared = isDeclared;
    }

    public String getName()
    {
        return name;
    }

    public synchronized void setName(String name)
    {
        if(name != null)
        {
            this.name = name;
            sig = null;
            subSig = null;
        }
    }

    public Type getType()
    {
        return type;
    }

    public synchronized void setType(Type t)
    {
        if(t != null)
        {
            type = t;
            sig = null;
            subSig = null;
        }
    }

    public boolean isPublic()
    {
        return Modifier.isPublic(getModifiers());
    }

    public boolean isProtected()
    {
        return Modifier.isProtected(getModifiers());
    }

    public boolean isPrivate()
    {
        return Modifier.isPrivate(getModifiers());
    }

    public boolean isStatic()
    {
        return Modifier.isStatic(getModifiers());
    }

    public boolean isFinal()
    {
        return Modifier.isFinal(getModifiers());
    }

    public void setModifiers(int modifiers)
    {
        this.modifiers = modifiers;
    }

    public int getModifiers()
    {
        return modifiers;
    }

    public String toString()
    {
        return getSignature();
    }

    private String getOriginalStyleDeclaration()
    {
        String qualifiers = (new StringBuilder()).append(Modifier.toString(modifiers)).append(' ').append(type.toQuotedString()).toString().trim();
        if(qualifiers.isEmpty())
            return Scene.v().quotedNameOf(name);
        else
            return (new StringBuilder()).append(qualifiers).append(' ').append(Scene.v().quotedNameOf(name)).toString();
    }

    public String getDeclaration()
    {
        return getOriginalStyleDeclaration();
    }

    public final int getNumber()
    {
        return number;
    }

    public final void setNumber(int number)
    {
        this.number = number;
    }

    public SootFieldRef makeRef()
    {
        return Scene.v().makeFieldRef(declaringClass, name, type, isStatic());
    }

    protected String name;
    protected Type type;
    protected int modifiers;
    protected boolean isDeclared;
    protected SootClass declaringClass;
    protected boolean isPhantom;
    protected volatile String sig;
    protected volatile String subSig;
    private int number;
}
