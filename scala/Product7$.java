// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product7.scala

package scala;


// Referenced classes of package scala:
//            Some, Product7, Option

public final class Product7$
{

    public Option unapply(Product7 x)
    {
        return new Some(x);
    }

    private Product7$()
    {
    }

    public static final Product7$ MODULE$ = this;

    static 
    {
        new Product7$();
    }
}
