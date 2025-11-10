// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product14.scala

package scala;


// Referenced classes of package scala:
//            Some, Product14, Option

public final class Product14$
{

    public Option unapply(Product14 x)
    {
        return new Some(x);
    }

    private Product14$()
    {
    }

    public static final Product14$ MODULE$ = this;

    static 
    {
        new Product14$();
    }
}
