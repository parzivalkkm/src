// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MemberInstance.java

package polyglot.types;


// Referenced classes of package polyglot.types:
//            TypeObject, Flags, ReferenceType

public interface MemberInstance
    extends TypeObject
{

    public abstract Flags flags();

    public abstract ReferenceType container();
}
