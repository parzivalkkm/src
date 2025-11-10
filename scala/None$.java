// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Option.scala

package scala;

import java.util.NoSuchElementException;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.Nothing$;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala:
//            Option

public final class None$ extends Option
{

    public boolean isEmpty()
    {
        return true;
    }

    public Nothing$ get()
    {
        throw new NoSuchElementException("None.get");
    }

    public String productPrefix()
    {
        return "None";
    }

    public int productArity()
    {
        return 0;
    }

    public Object productElement(int x$1)
    {
        throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
    }

    public Iterator productIterator()
    {
        return ScalaRunTime$.MODULE$.typedProductIterator(this);
    }

    public boolean canEqual(Object x$1)
    {
        return x$1 instanceof None$;
    }

    public int hashCode()
    {
        return 0x252358;
    }

    public String toString()
    {
        return "None";
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object get()
    {
        throw get();
    }

    private None$()
    {
    }

    public static final None$ MODULE$ = this;

    static 
    {
        new None$();
    }
}
