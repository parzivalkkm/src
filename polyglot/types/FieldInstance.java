// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FieldInstance.java

package polyglot.types;


// Referenced classes of package polyglot.types:
//            VarInstance, MemberInstance, Flags, Type, 
//            ReferenceType

public interface FieldInstance
    extends VarInstance, MemberInstance
{

    public abstract FieldInstance flags(Flags flags1);

    public abstract FieldInstance name(String s);

    public abstract FieldInstance type(Type type1);

    public abstract FieldInstance container(ReferenceType referencetype);

    public abstract FieldInstance constantValue(Object obj);

    public abstract void setConstantValue(Object obj);
}
