// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product2.scala

package scala;


// Referenced classes of package scala:
//            Some, Product2, Option

public final class Product2$
{

    public Option unapply(Product2 x)
    {
        return new Some(x);
    }

    private Product2$()
    {
    }

    public static final Product2$ MODULE$ = this;

    static 
    {
        new Product2$();
    }
}
