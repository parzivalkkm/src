// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product20.scala

package scala;


// Referenced classes of package scala:
//            Some, Product20, Option

public final class Product20$
{

    public Option unapply(Product20 x)
    {
        return new Some(x);
    }

    private Product20$()
    {
    }

    public static final Product20$ MODULE$ = this;

    static 
    {
        new Product20$();
    }
}
