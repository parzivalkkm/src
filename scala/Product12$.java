// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product12.scala

package scala;


// Referenced classes of package scala:
//            Some, Product12, Option

public final class Product12$
{

    public Option unapply(Product12 x)
    {
        return new Some(x);
    }

    private Product12$()
    {
    }

    public static final Product12$ MODULE$ = this;

    static 
    {
        new Product12$();
    }
}
