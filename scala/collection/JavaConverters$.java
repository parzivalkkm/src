// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaConverters.scala

package scala.collection;

import java.util.Collection;
import java.util.Dictionary;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import scala.collection.convert.DecorateAsJava;
import scala.collection.convert.DecorateAsScala;
import scala.collection.convert.Decorators;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Seq;

// Referenced classes of package scala.collection:
//            Iterator, Iterable, Seq, Set, 
//            Map

public final class JavaConverters$
    implements DecorateAsJava, DecorateAsScala
{

    public scala.collection.convert.Decorators.AsScala asScalaIteratorConverter(Iterator i)
    {
        return scala.collection.convert.DecorateAsScala.class.asScalaIteratorConverter(this, i);
    }

    public scala.collection.convert.Decorators.AsScala enumerationAsScalaIteratorConverter(Enumeration i)
    {
        return scala.collection.convert.DecorateAsScala.class.enumerationAsScalaIteratorConverter(this, i);
    }

    public scala.collection.convert.Decorators.AsScala iterableAsScalaIterableConverter(Iterable i)
    {
        return scala.collection.convert.DecorateAsScala.class.iterableAsScalaIterableConverter(this, i);
    }

    public scala.collection.convert.Decorators.AsScala collectionAsScalaIterableConverter(Collection i)
    {
        return scala.collection.convert.DecorateAsScala.class.collectionAsScalaIterableConverter(this, i);
    }

    public scala.collection.convert.Decorators.AsScala asScalaBufferConverter(List l)
    {
        return scala.collection.convert.DecorateAsScala.class.asScalaBufferConverter(this, l);
    }

    public scala.collection.convert.Decorators.AsScala asScalaSetConverter(Set s)
    {
        return scala.collection.convert.DecorateAsScala.class.asScalaSetConverter(this, s);
    }

    public scala.collection.convert.Decorators.AsScala mapAsScalaMapConverter(Map m)
    {
        return scala.collection.convert.DecorateAsScala.class.mapAsScalaMapConverter(this, m);
    }

    /**
     * @deprecated Method asScalaConcurrentMapConverter is deprecated
     */

    public scala.collection.convert.Decorators.AsScala asScalaConcurrentMapConverter(ConcurrentMap m)
    {
        return scala.collection.convert.DecorateAsScala.class.asScalaConcurrentMapConverter(this, m);
    }

    public scala.collection.convert.Decorators.AsScala mapAsScalaConcurrentMapConverter(ConcurrentMap m)
    {
        return scala.collection.convert.DecorateAsScala.class.mapAsScalaConcurrentMapConverter(this, m);
    }

    public scala.collection.convert.Decorators.AsScala dictionaryAsScalaMapConverter(Dictionary p)
    {
        return scala.collection.convert.DecorateAsScala.class.dictionaryAsScalaMapConverter(this, p);
    }

    public scala.collection.convert.Decorators.AsScala propertiesAsScalaMapConverter(Properties p)
    {
        return scala.collection.convert.DecorateAsScala.class.propertiesAsScalaMapConverter(this, p);
    }

    public scala.collection.convert.Decorators.AsJava asJavaIteratorConverter(scala.collection.Iterator i)
    {
        return scala.collection.convert.DecorateAsJava.class.asJavaIteratorConverter(this, i);
    }

    public scala.collection.convert.Decorators.AsJavaEnumeration asJavaEnumerationConverter(scala.collection.Iterator i)
    {
        return scala.collection.convert.DecorateAsJava.class.asJavaEnumerationConverter(this, i);
    }

    public scala.collection.convert.Decorators.AsJava asJavaIterableConverter(Iterable i)
    {
        return scala.collection.convert.DecorateAsJava.class.asJavaIterableConverter(this, i);
    }

    public scala.collection.convert.Decorators.AsJavaCollection asJavaCollectionConverter(Iterable i)
    {
        return scala.collection.convert.DecorateAsJava.class.asJavaCollectionConverter(this, i);
    }

    public scala.collection.convert.Decorators.AsJava bufferAsJavaListConverter(Buffer b)
    {
        return scala.collection.convert.DecorateAsJava.class.bufferAsJavaListConverter(this, b);
    }

    public scala.collection.convert.Decorators.AsJava mutableSeqAsJavaListConverter(Seq b)
    {
        return scala.collection.convert.DecorateAsJava.class.mutableSeqAsJavaListConverter(this, b);
    }

    public scala.collection.convert.Decorators.AsJava seqAsJavaListConverter(scala.collection.Seq b)
    {
        return scala.collection.convert.DecorateAsJava.class.seqAsJavaListConverter(this, b);
    }

    public scala.collection.convert.Decorators.AsJava mutableSetAsJavaSetConverter(scala.collection.mutable.Set s)
    {
        return scala.collection.convert.DecorateAsJava.class.mutableSetAsJavaSetConverter(this, s);
    }

    public scala.collection.convert.Decorators.AsJava setAsJavaSetConverter(scala.collection.Set s)
    {
        return scala.collection.convert.DecorateAsJava.class.setAsJavaSetConverter(this, s);
    }

    public scala.collection.convert.Decorators.AsJava mutableMapAsJavaMapConverter(scala.collection.mutable.Map m)
    {
        return scala.collection.convert.DecorateAsJava.class.mutableMapAsJavaMapConverter(this, m);
    }

    public scala.collection.convert.Decorators.AsJavaDictionary asJavaDictionaryConverter(scala.collection.mutable.Map m)
    {
        return scala.collection.convert.DecorateAsJava.class.asJavaDictionaryConverter(this, m);
    }

    public scala.collection.convert.Decorators.AsJava mapAsJavaMapConverter(scala.collection.Map m)
    {
        return scala.collection.convert.DecorateAsJava.class.mapAsJavaMapConverter(this, m);
    }

    /**
     * @deprecated Method asJavaConcurrentMapConverter is deprecated
     */

    public scala.collection.convert.Decorators.AsJava asJavaConcurrentMapConverter(scala.collection.mutable.ConcurrentMap m)
    {
        return scala.collection.convert.DecorateAsJava.class.asJavaConcurrentMapConverter(this, m);
    }

    public scala.collection.convert.Decorators.AsJava mapAsJavaConcurrentMapConverter(scala.collection.concurrent.Map m)
    {
        return scala.collection.convert.DecorateAsJava.class.mapAsJavaConcurrentMapConverter(this, m);
    }

    /**
     * @deprecated Method asJavaListConverter is deprecated
     */

    public scala.collection.convert.Decorators.AsJava asJavaListConverter(Buffer b)
    {
        return bufferAsJavaListConverter(b);
    }

    /**
     * @deprecated Method asJavaListConverter is deprecated
     */

    public scala.collection.convert.Decorators.AsJava asJavaListConverter(Seq b)
    {
        return mutableSeqAsJavaListConverter(b);
    }

    /**
     * @deprecated Method asJavaListConverter is deprecated
     */

    public scala.collection.convert.Decorators.AsJava asJavaListConverter(scala.collection.Seq b)
    {
        return seqAsJavaListConverter(b);
    }

    /**
     * @deprecated Method asJavaSetConverter is deprecated
     */

    public scala.collection.convert.Decorators.AsJava asJavaSetConverter(scala.collection.mutable.Set s)
    {
        return mutableSetAsJavaSetConverter(s);
    }

    /**
     * @deprecated Method asJavaSetConverter is deprecated
     */

    public scala.collection.convert.Decorators.AsJava asJavaSetConverter(scala.collection.Set s)
    {
        return setAsJavaSetConverter(s);
    }

    /**
     * @deprecated Method asJavaMapConverter is deprecated
     */

    public scala.collection.convert.Decorators.AsJava asJavaMapConverter(scala.collection.mutable.Map m)
    {
        return mutableMapAsJavaMapConverter(m);
    }

    /**
     * @deprecated Method asJavaMapConverter is deprecated
     */

    public scala.collection.convert.Decorators.AsJava asJavaMapConverter(scala.collection.Map m)
    {
        return mapAsJavaMapConverter(m);
    }

    /**
     * @deprecated Method asScalaIterableConverter is deprecated
     */

    public scala.collection.convert.Decorators.AsScala asScalaIterableConverter(Iterable i)
    {
        return iterableAsScalaIterableConverter(i);
    }

    /**
     * @deprecated Method asScalaIterableConverter is deprecated
     */

    public scala.collection.convert.Decorators.AsScala asScalaIterableConverter(Collection i)
    {
        return collectionAsScalaIterableConverter(i);
    }

    /**
     * @deprecated Method asScalaMapConverter is deprecated
     */

    public scala.collection.convert.Decorators.AsScala asScalaMapConverter(Map m)
    {
        return mapAsScalaMapConverter(m);
    }

    /**
     * @deprecated Method asScalaMapConverter is deprecated
     */

    public scala.collection.convert.Decorators.AsScala asScalaMapConverter(Properties p)
    {
        return propertiesAsScalaMapConverter(p);
    }

    private JavaConverters$()
    {
        scala.collection.convert.DecorateAsJava.class.$init$(this);
        scala.collection.convert.DecorateAsScala.class.$init$(this);
    }

    public static final JavaConverters$ MODULE$ = this;

    static 
    {
        new JavaConverters$();
    }
}
