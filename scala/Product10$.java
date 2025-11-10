// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product10.scala

package scala;


// Referenced classes of package scala:
//            Some, Product10, Option

public final class Product10$
{

    public Option unapply(Product10 x)
    {
        return new Some(x);
    }

    private Product10$()
    {
    }

    public static final Product10$ MODULE$ = this;

    static 
    {
        new Product10$();
    }
}
