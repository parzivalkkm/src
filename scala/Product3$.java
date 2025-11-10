// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product3.scala

package scala;


// Referenced classes of package scala:
//            Some, Product3, Option

public final class Product3$
{

    public Option unapply(Product3 x)
    {
        return new Some(x);
    }

    private Product3$()
    {
    }

    public static final Product3$ MODULE$ = this;

    static 
    {
        new Product3$();
    }
}
