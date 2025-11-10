// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection.parallel.mutable;


// Referenced classes of package scala.collection.parallel.mutable:
//            ResizableParArrayCombiner$

public final class package$
{

    public ResizableParArrayCombiner$ ParArrayCombiner()
    {
        return ParArrayCombiner;
    }

    private package$()
    {
        ParArrayCombiner = ResizableParArrayCombiner$.MODULE$;
    }

    public static final package$ MODULE$ = this;
    private final ResizableParArrayCombiner$ ParArrayCombiner;

    static 
    {
        new package$();
    }
}
