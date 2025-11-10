// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product16.scala

package scala;


// Referenced classes of package scala:
//            Some, Product16, Option

public final class Product16$
{

    public Option unapply(Product16 x)
    {
        return new Some(x);
    }

    private Product16$()
    {
    }

    public static final Product16$ MODULE$ = this;

    static 
    {
        new Product16$();
    }
}
