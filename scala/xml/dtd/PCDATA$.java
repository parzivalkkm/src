// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ContentModel.scala

package scala.xml.dtd;

import scala.Product;
import scala.Serializable;
import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.xml.dtd:
//            ContentModel

public final class PCDATA$ extends ContentModel
    implements Product, Serializable
{

    public StringBuilder buildString(StringBuilder sb)
    {
        return sb.append("(#PCDATA)");
    }

    public String productPrefix()
    {
        return "PCDATA";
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
        return x$1 instanceof PCDATA$;
    }

    public int hashCode()
    {
        return 0x8c53c01d;
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private PCDATA$()
    {
        scala.Product.class.$init$(this);
    }

    public static final PCDATA$ MODULE$ = this;

    static 
    {
        new PCDATA$();
    }
}
