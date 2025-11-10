// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InitializerInstance.java

package polyglot.types;


// Referenced classes of package polyglot.types:
//            CodeInstance, Flags, ClassType

public interface InitializerInstance
    extends CodeInstance
{

    public abstract InitializerInstance flags(Flags flags1);

    public abstract InitializerInstance container(ClassType classtype);
}
