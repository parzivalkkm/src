// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ArrayType.java

package polyglot.types;


// Referenced classes of package polyglot.types:
//            ReferenceType, Type, FieldInstance, MethodInstance

public interface ArrayType
    extends ReferenceType
{

    public abstract Type base();

    public abstract ArrayType base(Type type);

    public abstract Type ultimateBase();

    public abstract FieldInstance lengthField();

    public abstract MethodInstance cloneMethod();

    public abstract int dims();
}
