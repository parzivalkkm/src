// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product21.scala

package scala;


// Referenced classes of package scala:
//            Some, Product21, Option

public final class Product21$
{

    public Option unapply(Product21 x)
    {
        return new Some(x);
    }

    private Product21$()
    {
    }

    public static final Product21$ MODULE$ = this;

    static 
    {
        new Product21$();
    }
}
