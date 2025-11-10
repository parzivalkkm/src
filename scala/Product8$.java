// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product8.scala

package scala;


// Referenced classes of package scala:
//            Some, Product8, Option

public final class Product8$
{

    public Option unapply(Product8 x)
    {
        return new Some(x);
    }

    private Product8$()
    {
    }

    public static final Product8$ MODULE$ = this;

    static 
    {
        new Product8$();
    }
}
