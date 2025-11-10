// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Document.scala

package scala.text;

import scala.Product;
import scala.Serializable;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.text:
//            Document

public final class DocBreak$ extends Document
    implements Product, Serializable
{

    public String productPrefix()
    {
        return "DocBreak";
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
        return x$1 instanceof DocBreak$;
    }

    public int hashCode()
    {
        return 0x346acac7;
    }

    public String toString()
    {
        return "DocBreak";
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private DocBreak$()
    {
        scala.Product.class.$init$(this);
    }

    public static final DocBreak$ MODULE$ = this;

    static 
    {
        new DocBreak$();
    }
}
