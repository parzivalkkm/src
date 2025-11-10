// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TopLevelResolver.java

package polyglot.types;


// Referenced classes of package polyglot.types:
//            Resolver

public interface TopLevelResolver
    extends Resolver
{

    public abstract boolean packageExists(String s);
}
