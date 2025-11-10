// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Qualifier.java

package polyglot.types;


// Referenced classes of package polyglot.types:
//            TypeObject, Package, Type

public interface Qualifier
    extends TypeObject
{

    public abstract boolean isPackage();

    public abstract Package toPackage();

    public abstract boolean isType();

    public abstract Type toType();
}
