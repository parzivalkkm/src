// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decl.scala

package scala.xml.dtd;

import scala.Product;
import scala.Serializable;
import scala.collection.Iterator;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;

// Referenced classes of package scala.xml.dtd:
//            DefaultDecl

public final class REQUIRED$ extends DefaultDecl
    implements Product, Serializable
{

    public String toString()
    {
        return "#REQUIRED";
    }

    public StringBuilder buildString(StringBuilder sb)
    {
        return sb.append("#REQUIRED");
    }

    public String productPrefix()
    {
        return "REQUIRED";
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
        return x$1 instanceof REQUIRED$;
    }

    public int hashCode()
    {
        return 0x17371b9f;
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private REQUIRED$()
    {
        scala.Product.class.$init$(this);
    }

    public static final REQUIRED$ MODULE$ = this;

    static 
    {
        new REQUIRED$();
    }
}
