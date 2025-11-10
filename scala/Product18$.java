// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product18.scala

package scala;


// Referenced classes of package scala:
//            Some, Product18, Option

public final class Product18$
{

    public Option unapply(Product18 x)
    {
        return new Some(x);
    }

    private Product18$()
    {
    }

    public static final Product18$ MODULE$ = this;

    static 
    {
        new Product18$();
    }
}
