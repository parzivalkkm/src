// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product17.scala

package scala;


// Referenced classes of package scala:
//            Some, Product17, Option

public final class Product17$
{

    public Option unapply(Product17 x)
    {
        return new Some(x);
    }

    private Product17$()
    {
    }

    public static final Product17$ MODULE$ = this;

    static 
    {
        new Product17$();
    }
}
