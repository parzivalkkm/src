// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product22.scala

package scala;


// Referenced classes of package scala:
//            Some, Product22, Option

public final class Product22$
{

    public Option unapply(Product22 x)
    {
        return new Some(x);
    }

    private Product22$()
    {
    }

    public static final Product22$ MODULE$ = this;

    static 
    {
        new Product22$();
    }
}
