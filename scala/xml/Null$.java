// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Null.scala

package scala.xml;

import scala.Function1;
import scala.Predef$;
import scala.Product;
import scala.collection.IndexedSeqOptimized;
import scala.collection.Iterator;
import scala.collection.Iterator$;
import scala.collection.Seq;
import scala.collection.immutable.Nil$;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;
import scala.runtime.ScalaRunTime$;
import scala.xml.parsing.TokenTests;

// Referenced classes of package scala.xml:
//            MetaData, TopScope$, Utility$, NamespaceBinding, 
//            Node, Equality

public final class Null$ extends MetaData
    implements Product
{

    public Iterator iterator()
    {
        return Iterator$.MODULE$.empty();
    }

    public int size()
    {
        return 0;
    }

    public MetaData append(MetaData m, NamespaceBinding scope)
    {
        return m;
    }

    public NamespaceBinding append$default$2()
    {
        return TopScope$.MODULE$;
    }

    public MetaData filter(Function1 f)
    {
        return this;
    }

    public MetaData copy(MetaData next)
    {
        return next;
    }

    public scala.runtime.Null$ getNamespace(Node owner)
    {
        return null;
    }

    public boolean hasNext()
    {
        return false;
    }

    public scala.runtime.Null$ next()
    {
        return null;
    }

    public scala.runtime.Null$ key()
    {
        return null;
    }

    public scala.runtime.Null$ value()
    {
        return null;
    }

    public boolean isPrefixed()
    {
        return false;
    }

    public int length()
    {
        return 0;
    }

    public int length(int i)
    {
        return i;
    }

    public boolean strict_$eq$eq(Equality other)
    {
        boolean flag;
        if(other instanceof MetaData)
        {
            MetaData metadata = (MetaData)other;
            flag = metadata.length() == 0;
        } else
        {
            flag = false;
        }
        return flag;
    }

    public Seq basisForHashCode()
    {
        return Nil$.MODULE$;
    }

    public scala.runtime.Null$ apply(String namespace, NamespaceBinding scope, String key)
    {
        return null;
    }

    public Seq apply(String key)
    {
        Predef$ predef$ = Predef$.MODULE$;
        if(Utility$.MODULE$.isNameStart(BoxesRunTime.unboxToChar((new StringOps(key)).head())))
            return null;
        else
            throw new IllegalArgumentException((new StringBuilder()).append("not a valid attribute name '").append(key).append("', so can never match !").toString());
    }

    public void toString1(StringBuilder stringbuilder)
    {
    }

    public String toString1()
    {
        return "";
    }

    public String toString()
    {
        return "";
    }

    public StringBuilder buildString(StringBuilder sb)
    {
        return sb;
    }

    public boolean wellformed(NamespaceBinding scope)
    {
        return true;
    }

    public Null$ remove(String key)
    {
        return this;
    }

    public Null$ remove(String namespace, NamespaceBinding scope, String key)
    {
        return this;
    }

    public String productPrefix()
    {
        return "Null";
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

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile MetaData remove(String namespace, NamespaceBinding scope, String key)
    {
        return remove(namespace, scope, key);
    }

    public volatile MetaData remove(String key)
    {
        return remove(key);
    }

    public volatile Seq apply(String namespace_uri, NamespaceBinding scp, String k)
    {
        apply(namespace_uri, scp, k);
        return null;
    }

    public volatile Seq value()
    {
        value();
        return null;
    }

    public volatile String key()
    {
        key();
        return null;
    }

    public volatile MetaData next()
    {
        next();
        return null;
    }

    public volatile String getNamespace(Node owner)
    {
        getNamespace(owner);
        return null;
    }

    public volatile Object filter(Function1 p)
    {
        return filter(p);
    }

    private Null$()
    {
        scala.Product.class.$init$(this);
    }

    public static final Null$ MODULE$ = this;

    static 
    {
        new Null$();
    }
}
