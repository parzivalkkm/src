// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WrapAsJava.scala

package scala.collection.convert;

import java.util.Collection;
import java.util.Dictionary;
import java.util.Enumeration;
import java.util.List;
import scala.collection.Iterable;
import scala.collection.Iterator;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.ConcurrentMap;
import scala.collection.mutable.Map;
import scala.collection.mutable.Seq;
import scala.collection.mutable.Set;

// Referenced classes of package scala.collection.convert:
//            WrapAsJava

public final class WrapAsJava$
    implements WrapAsJava
{

    public java.util.Iterator asJavaIterator(Iterator it)
    {
        return WrapAsJava.class.asJavaIterator(this, it);
    }

    public Enumeration asJavaEnumeration(Iterator it)
    {
        return WrapAsJava.class.asJavaEnumeration(this, it);
    }

    public Iterable asJavaIterable(Iterable i)
    {
        return WrapAsJava.class.asJavaIterable(this, i);
    }

    public Collection asJavaCollection(Iterable it)
    {
        return WrapAsJava.class.asJavaCollection(this, it);
    }

    public List bufferAsJavaList(Buffer b)
    {
        return WrapAsJava.class.bufferAsJavaList(this, b);
    }

    public List mutableSeqAsJavaList(Seq seq)
    {
        return WrapAsJava.class.mutableSeqAsJavaList(this, seq);
    }

    public List seqAsJavaList(scala.collection.Seq seq)
    {
        return WrapAsJava.class.seqAsJavaList(this, seq);
    }

    public java.util.Set mutableSetAsJavaSet(Set s)
    {
        return WrapAsJava.class.mutableSetAsJavaSet(this, s);
    }

    public java.util.Set setAsJavaSet(scala.collection.Set s)
    {
        return WrapAsJava.class.setAsJavaSet(this, s);
    }

    public java.util.Map mutableMapAsJavaMap(Map m)
    {
        return WrapAsJava.class.mutableMapAsJavaMap(this, m);
    }

    public Dictionary asJavaDictionary(Map m)
    {
        return WrapAsJava.class.asJavaDictionary(this, m);
    }

    public java.util.Map mapAsJavaMap(scala.collection.Map m)
    {
        return WrapAsJava.class.mapAsJavaMap(this, m);
    }

    /**
     * @deprecated Method asJavaConcurrentMap is deprecated
     */

    public java.util.concurrent.ConcurrentMap asJavaConcurrentMap(ConcurrentMap m)
    {
        return WrapAsJava.class.asJavaConcurrentMap(this, m);
    }

    public java.util.concurrent.ConcurrentMap mapAsJavaConcurrentMap(scala.collection.concurrent.Map m)
    {
        return WrapAsJava.class.mapAsJavaConcurrentMap(this, m);
    }

    private WrapAsJava$()
    {
        WrapAsJava.class.$init$(this);
    }

    public static final WrapAsJava$ MODULE$ = this;

    static 
    {
        new WrapAsJava$();
    }
}
