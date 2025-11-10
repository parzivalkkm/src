// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   WrapAsScala.scala

package scala.collection.convert;

import java.util.Collection;
import java.util.Dictionary;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import scala.collection.Iterable;
import scala.collection.mutable.Buffer;

// Referenced classes of package scala.collection.convert:
//            WrapAsScala

public final class WrapAsScala$
    implements WrapAsScala
{

    public scala.collection.Iterator asScalaIterator(Iterator it)
    {
        return WrapAsScala.class.asScalaIterator(this, it);
    }

    public scala.collection.Iterator enumerationAsScalaIterator(Enumeration i)
    {
        return WrapAsScala.class.enumerationAsScalaIterator(this, i);
    }

    public Iterable iterableAsScalaIterable(Iterable i)
    {
        return WrapAsScala.class.iterableAsScalaIterable(this, i);
    }

    public Iterable collectionAsScalaIterable(Collection i)
    {
        return WrapAsScala.class.collectionAsScalaIterable(this, i);
    }

    public Buffer asScalaBuffer(List l)
    {
        return WrapAsScala.class.asScalaBuffer(this, l);
    }

    public scala.collection.mutable.Set asScalaSet(Set s)
    {
        return WrapAsScala.class.asScalaSet(this, s);
    }

    public scala.collection.mutable.Map mapAsScalaMap(Map m)
    {
        return WrapAsScala.class.mapAsScalaMap(this, m);
    }

    /**
     * @deprecated Method asScalaConcurrentMap is deprecated
     */

    public scala.collection.mutable.ConcurrentMap asScalaConcurrentMap(ConcurrentMap m)
    {
        return WrapAsScala.class.asScalaConcurrentMap(this, m);
    }

    public scala.collection.concurrent.Map mapAsScalaConcurrentMap(ConcurrentMap m)
    {
        return WrapAsScala.class.mapAsScalaConcurrentMap(this, m);
    }

    public scala.collection.mutable.Map dictionaryAsScalaMap(Dictionary p)
    {
        return WrapAsScala.class.dictionaryAsScalaMap(this, p);
    }

    public scala.collection.mutable.Map propertiesAsScalaMap(Properties p)
    {
        return WrapAsScala.class.propertiesAsScalaMap(this, p);
    }

    /**
     * @deprecated Method mapAsScalaDeprecatedConcurrentMap is deprecated
     */

    public scala.collection.mutable.ConcurrentMap mapAsScalaDeprecatedConcurrentMap(ConcurrentMap m)
    {
        return LowPriorityWrapAsScala.class.mapAsScalaDeprecatedConcurrentMap(this, m);
    }

    private WrapAsScala$()
    {
        LowPriorityWrapAsScala.class.$init$(this);
        WrapAsScala.class.$init$(this);
    }

    public static final WrapAsScala$ MODULE$ = this;

    static 
    {
        new WrapAsScala$();
    }
}
