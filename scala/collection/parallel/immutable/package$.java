// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection.parallel.immutable;


// Referenced classes of package scala.collection.parallel.immutable:
//            Repetition

public final class package$
{

    public Repetition repetition(Object elem, int len)
    {
        return new Repetition(elem, len);
    }

    private package$()
    {
    }

    public static final package$ MODULE$ = this;

    static 
    {
        new package$();
    }
}
