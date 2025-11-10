// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   VarInstance.java

package polyglot.types;


// Referenced classes of package polyglot.types:
//            TypeObject, Flags, Type

public interface VarInstance
    extends TypeObject
{

    public abstract Flags flags();

    public abstract String name();

    public abstract Type type();

    public abstract Object constantValue();

    public abstract boolean isConstant();

    public abstract void setType(Type type1);

    public abstract void setFlags(Flags flags1);
}
