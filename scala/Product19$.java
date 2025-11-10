// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product19.scala

package scala;


// Referenced classes of package scala:
//            Some, Product19, Option

public final class Product19$
{

    public Option unapply(Product19 x)
    {
        return new Some(x);
    }

    private Product19$()
    {
    }

    public static final Product19$ MODULE$ = this;

    static 
    {
        new Product19$();
    }
}
