// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PagedSeq.scala

package scala.collection.immutable;

import scala.Function3;
import scala.reflect.ClassTag;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

public class Page
{

    public int num()
    {
        return num;
    }

    private final int PageSize()
    {
        return 4096;
    }

    public Page next()
    {
        return next;
    }

    public void next_$eq(Page x$1)
    {
        next = x$1;
    }

    public Page later()
    {
        return later;
    }

    public void later_$eq(Page x$1)
    {
        later = x$1;
    }

    public int filled()
    {
        return filled;
    }

    public void filled_$eq(int x$1)
    {
        filled = x$1;
    }

    public boolean isLast()
    {
        return isLast;
    }

    public void isLast_$eq(boolean x$1)
    {
        isLast = x$1;
    }

    public final Object data()
    {
        return data;
    }

    public final int start()
    {
        return num() * 4096;
    }

    public final int end()
    {
        return start() + filled();
    }

    public final Page latest()
    {
        if(later().next() != null)
            later_$eq(later().next().latest());
        return later();
    }

    public Object apply(int index)
    {
        if(index < start() || index - start() >= filled())
            throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(index).toString());
        else
            return ScalaRunTime$.MODULE$.array_apply(data(), index - start());
    }

    public final Page addMore(Function3 more)
    {
        for(; filled() == 4096; this = next())
            next_$eq(new Page(num() + 1, evidence$5));

        int count = BoxesRunTime.unboxToInt(more.apply(data(), BoxesRunTime.boxToInteger(filled()), BoxesRunTime.boxToInteger(4096 - filled())));
        if(count < 0)
            isLast_$eq(true);
        else
            filled_$eq(filled() + count);
        return this;
    }

    public Page(int num, ClassTag evidence$5)
    {
        this.num = num;
        this.evidence$5 = evidence$5;
        super();
        next = null;
        later = this;
        filled = 0;
        isLast = false;
        data = evidence$5.newArray(4096);
    }

    private final int num;
    private final ClassTag evidence$5;
    private final int PageSize;
    private Page next;
    private Page later;
    private int filled;
    private boolean isLast;
    private final Object data;
}
