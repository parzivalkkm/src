// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product1.scala

package scala;


// Referenced classes of package scala:
//            Some, Product1, Option

public final class Product1$
{

    public Option unapply(Product1 x)
    {
        return new Some(x);
    }

    private Product1$()
    {
    }

    public static final Product1$ MODULE$ = this;

    static 
    {
        new Product1$();
    }
}
