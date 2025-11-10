// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product4.scala

package scala;


// Referenced classes of package scala:
//            Some, Product4, Option

public final class Product4$
{

    public Option unapply(Product4 x)
    {
        return new Some(x);
    }

    private Product4$()
    {
    }

    public static final Product4$ MODULE$ = this;

    static 
    {
        new Product4$();
    }
}
