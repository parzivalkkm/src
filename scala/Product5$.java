// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product5.scala

package scala;


// Referenced classes of package scala:
//            Some, Product5, Option

public final class Product5$
{

    public Option unapply(Product5 x)
    {
        return new Some(x);
    }

    private Product5$()
    {
    }

    public static final Product5$ MODULE$ = this;

    static 
    {
        new Product5$();
    }
}
