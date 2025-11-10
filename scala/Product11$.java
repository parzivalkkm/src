// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product11.scala

package scala;


// Referenced classes of package scala:
//            Some, Product11, Option

public final class Product11$
{

    public Option unapply(Product11 x)
    {
        return new Some(x);
    }

    private Product11$()
    {
    }

    public static final Product11$ MODULE$ = this;

    static 
    {
        new Product11$();
    }
}
