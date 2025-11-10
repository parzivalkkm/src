// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassResolver.java

package polyglot.types;


// Referenced classes of package polyglot.types:
//            Resolver, SemanticException, Named

public abstract class ClassResolver
    implements Resolver
{

    public ClassResolver()
    {
    }

    public abstract Named find(String s)
        throws SemanticException;
}
