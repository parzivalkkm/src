// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LocalInstance.java

package polyglot.types;


// Referenced classes of package polyglot.types:
//            VarInstance, Flags, Type

public interface LocalInstance
    extends VarInstance
{

    public abstract LocalInstance flags(Flags flags1);

    public abstract LocalInstance name(String s);

    public abstract LocalInstance type(Type type1);

    public abstract LocalInstance constantValue(Object obj);

    public abstract void setConstantValue(Object obj);
}
