// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Named.java

package polyglot.types;


// Referenced classes of package polyglot.types:
//            TypeObject

public interface Named
    extends TypeObject
{

    public abstract String name();

    public abstract String fullName();
}
