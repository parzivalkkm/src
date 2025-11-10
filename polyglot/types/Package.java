// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Package.java

package polyglot.types;


// Referenced classes of package polyglot.types:
//            Qualifier, Named, Resolver

public interface Package
    extends Qualifier, Named
{

    public abstract Package prefix();

    public abstract String translate(Resolver resolver);
}
