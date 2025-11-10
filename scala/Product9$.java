// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product9.scala

package scala;


// Referenced classes of package scala:
//            Some, Product9, Option

public final class Product9$
{

    public Option unapply(Product9 x)
    {
        return new Some(x);
    }

    private Product9$()
    {
    }

    public static final Product9$ MODULE$ = this;

    static 
    {
        new Product9$();
    }
}
