// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product15.scala

package scala;


// Referenced classes of package scala:
//            Some, Product15, Option

public final class Product15$
{

    public Option unapply(Product15 x)
    {
        return new Some(x);
    }

    private Product15$()
    {
    }

    public static final Product15$ MODULE$ = this;

    static 
    {
        new Product15$();
    }
}
