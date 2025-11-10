// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product13.scala

package scala;


// Referenced classes of package scala:
//            Some, Product13, Option

public final class Product13$
{

    public Option unapply(Product13 x)
    {
        return new Some(x);
    }

    private Product13$()
    {
    }

    public static final Product13$ MODULE$ = this;

    static 
    {
        new Product13$();
    }
}
