// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   JavaConversions.scala

package scala.collection;

import java.util.Collection;
import java.util.Dictionary;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import scala.collection.convert.WrapAsJava;
import scala.collection.convert.WrapAsScala;
import scala.collection.convert.Wrappers;
import scala.collection.convert.Wrappers$;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.ConcurrentMap;
import scala.collection.mutable.Map;
import scala.collection.mutable.Seq;
import scala.collection.mutable.Set;

// Referenced classes of package scala.collection:
//            Iterator, Iterable, Seq, Set, 
//            Map

public final class JavaConversions$
    implements WrapAsScala, WrapAsJava
{

    public Iterator asJavaIterator(scala.collection.Iterator it)
    {
        return scala.collection.convert.WrapAsJava.class.asJavaIterator(this, it);
    }

    public Enumeration asJavaEnumeration(scala.collection.Iterator it)
    {
        return scala.collection.convert.WrapAsJava.class.asJavaEnumeration(this, it);
    }

    public Iterable asJavaIterable(Iterable i)
    {
        return scala.collection.convert.WrapAsJava.class.asJavaIterable(this, i);
    }

    public Collection asJavaCollection(Iterable it)
    {
        return scala.collection.convert.WrapAsJava.class.asJavaCollection(this, it);
    }

    public List bufferAsJavaList(Buffer b)
    {
        return scala.collection.convert.WrapAsJava.class.bufferAsJavaList(this, b);
    }

    public List mutableSeqAsJavaList(Seq seq)
    {
        return scala.collection.convert.WrapAsJava.class.mutableSeqAsJavaList(this, seq);
    }

    public List seqAsJavaList(scala.collection.Seq seq)
    {
        return scala.collection.convert.WrapAsJava.class.seqAsJavaList(this, seq);
    }

    public java.util.Set mutableSetAsJavaSet(Set s)
    {
        return scala.collection.convert.WrapAsJava.class.mutableSetAsJavaSet(this, s);
    }

    public java.util.Set setAsJavaSet(scala.collection.Set s)
    {
        return scala.collection.convert.WrapAsJava.class.setAsJavaSet(this, s);
    }

    public java.util.Map mutableMapAsJavaMap(Map m)
    {
        return scala.collection.convert.WrapAsJava.class.mutableMapAsJavaMap(this, m);
    }

    public Dictionary asJavaDictionary(Map m)
    {
        return scala.collection.convert.WrapAsJava.class.asJavaDictionary(this, m);
    }

    public java.util.Map mapAsJavaMap(scala.collection.Map m)
    {
        return scala.collection.convert.WrapAsJava.class.mapAsJavaMap(this, m);
    }

    /**
     * @deprecated Method asJavaConcurrentMap is deprecated
     */

    public java.util.concurrent.ConcurrentMap asJavaConcurrentMap(ConcurrentMap m)
    {
        return scala.collection.convert.WrapAsJava.class.asJavaConcurrentMap(this, m);
    }

    public java.util.concurrent.ConcurrentMap mapAsJavaConcurrentMap(scala.collection.concurrent.Map m)
    {
        return scala.collection.convert.WrapAsJava.class.mapAsJavaConcurrentMap(this, m);
    }

    public scala.collection.Iterator asScalaIterator(Iterator it)
    {
        return scala.collection.convert.WrapAsScala.class.asScalaIterator(this, it);
    }

    public scala.collection.Iterator enumerationAsScalaIterator(Enumeration i)
    {
        return scala.collection.convert.WrapAsScala.class.enumerationAsScalaIterator(this, i);
    }

    public Iterable iterableAsScalaIterable(Iterable i)
    {
        return scala.collection.convert.WrapAsScala.class.iterableAsScalaIterable(this, i);
    }

    public Iterable collectionAsScalaIterable(Collection i)
    {
        return scala.collection.convert.WrapAsScala.class.collectionAsScalaIterable(this, i);
    }

    public Buffer asScalaBuffer(List l)
    {
        return scala.collection.convert.WrapAsScala.class.asScalaBuffer(this, l);
    }

    public Set asScalaSet(java.util.Set s)
    {
        return scala.collection.convert.WrapAsScala.class.asScalaSet(this, s);
    }

    public Map mapAsScalaMap(java.util.Map m)
    {
        return scala.collection.convert.WrapAsScala.class.mapAsScalaMap(this, m);
    }

    /**
     * @deprecated Method asScalaConcurrentMap is deprecated
     */

    public ConcurrentMap asScalaConcurrentMap(java.util.concurrent.ConcurrentMap m)
    {
        return scala.collection.convert.WrapAsScala.class.asScalaConcurrentMap(this, m);
    }

    public scala.collection.concurrent.Map mapAsScalaConcurrentMap(java.util.concurrent.ConcurrentMap m)
    {
        return scala.collection.convert.WrapAsScala.class.mapAsScalaConcurrentMap(this, m);
    }

    public Map dictionaryAsScalaMap(Dictionary p)
    {
        return scala.collection.convert.WrapAsScala.class.dictionaryAsScalaMap(this, p);
    }

    public Map propertiesAsScalaMap(Properties p)
    {
        return scala.collection.convert.WrapAsScala.class.propertiesAsScalaMap(this, p);
    }

    /**
     * @deprecated Method mapAsScalaDeprecatedConcurrentMap is deprecated
     */

    public ConcurrentMap mapAsScalaDeprecatedConcurrentMap(java.util.concurrent.ConcurrentMap m)
    {
        return scala.collection.convert.LowPriorityWrapAsScala.class.mapAsScalaDeprecatedConcurrentMap(this, m);
    }

    /**
     * @deprecated Method DictionaryWrapper is deprecated
     */

    public scala.collection.convert.Wrappers.DictionaryWrapper. DictionaryWrapper()
    {
        return DictionaryWrapper;
    }

    /**
     * @deprecated Method IterableWrapper is deprecated
     */

    public scala.collection.convert.Wrappers.IterableWrapper. IterableWrapper()
    {
        return IterableWrapper;
    }

    /**
     * @deprecated Method IteratorWrapper is deprecated
     */

    public scala.collection.convert.Wrappers.IteratorWrapper. IteratorWrapper()
    {
        return IteratorWrapper;
    }

    /**
     * @deprecated Method JCollectionWrapper is deprecated
     */

    public scala.collection.convert.Wrappers.JCollectionWrapper. JCollectionWrapper()
    {
        return JCollectionWrapper;
    }

    /**
     * @deprecated Method JConcurrentMapWrapper is deprecated
     */

    public scala.collection.convert.Wrappers.JConcurrentMapWrapper. JConcurrentMapWrapper()
    {
        return JConcurrentMapWrapper;
    }

    /**
     * @deprecated Method JDictionaryWrapper is deprecated
     */

    public scala.collection.convert.Wrappers.JDictionaryWrapper. JDictionaryWrapper()
    {
        return JDictionaryWrapper;
    }

    /**
     * @deprecated Method JEnumerationWrapper is deprecated
     */

    public scala.collection.convert.Wrappers.JEnumerationWrapper. JEnumerationWrapper()
    {
        return JEnumerationWrapper;
    }

    /**
     * @deprecated Method JIterableWrapper is deprecated
     */

    public scala.collection.convert.Wrappers.JIterableWrapper. JIterableWrapper()
    {
        return JIterableWrapper;
    }

    /**
     * @deprecated Method JIteratorWrapper is deprecated
     */

    public scala.collection.convert.Wrappers.JIteratorWrapper. JIteratorWrapper()
    {
        return JIteratorWrapper;
    }

    /**
     * @deprecated Method JListWrapper is deprecated
     */

    public scala.collection.convert.Wrappers.JListWrapper. JListWrapper()
    {
        return JListWrapper;
    }

    /**
     * @deprecated Method JMapWrapper is deprecated
     */

    public scala.collection.convert.Wrappers.JMapWrapper. JMapWrapper()
    {
        return JMapWrapper;
    }

    /**
     * @deprecated Method JPropertiesWrapper is deprecated
     */

    public scala.collection.convert.Wrappers.JPropertiesWrapper. JPropertiesWrapper()
    {
        return JPropertiesWrapper;
    }

    /**
     * @deprecated Method JSetWrapper is deprecated
     */

    public scala.collection.convert.Wrappers.JSetWrapper. JSetWrapper()
    {
        return JSetWrapper;
    }

    /**
     * @deprecated Method MutableBufferWrapper is deprecated
     */

    public scala.collection.convert.Wrappers.MutableBufferWrapper. MutableBufferWrapper()
    {
        return MutableBufferWrapper;
    }

    /**
     * @deprecated Method MutableMapWrapper is deprecated
     */

    public scala.collection.convert.Wrappers.MutableMapWrapper. MutableMapWrapper()
    {
        return MutableMapWrapper;
    }

    /**
     * @deprecated Method MutableSeqWrapper is deprecated
     */

    public scala.collection.convert.Wrappers.MutableSeqWrapper. MutableSeqWrapper()
    {
        return MutableSeqWrapper;
    }

    /**
     * @deprecated Method MutableSetWrapper is deprecated
     */

    public scala.collection.convert.Wrappers.MutableSetWrapper. MutableSetWrapper()
    {
        return MutableSetWrapper;
    }

    /**
     * @deprecated Method SeqWrapper is deprecated
     */

    public scala.collection.convert.Wrappers.SeqWrapper. SeqWrapper()
    {
        return SeqWrapper;
    }

    /**
     * @deprecated Method asJavaList is deprecated
     */

    public List asJavaList(Buffer b)
    {
        return bufferAsJavaList(b);
    }

    /**
     * @deprecated Method asJavaList is deprecated
     */

    public List asJavaList(Seq b)
    {
        return mutableSeqAsJavaList(b);
    }

    /**
     * @deprecated Method asJavaList is deprecated
     */

    public List asJavaList(scala.collection.Seq b)
    {
        return seqAsJavaList(b);
    }

    /**
     * @deprecated Method asJavaSet is deprecated
     */

    public java.util.Set asJavaSet(Set s)
    {
        return mutableSetAsJavaSet(s);
    }

    /**
     * @deprecated Method asJavaSet is deprecated
     */

    public java.util.Set asJavaSet(scala.collection.Set s)
    {
        return setAsJavaSet(s);
    }

    /**
     * @deprecated Method asJavaMap is deprecated
     */

    public java.util.Map asJavaMap(Map m)
    {
        return mutableMapAsJavaMap(m);
    }

    /**
     * @deprecated Method asJavaMap is deprecated
     */

    public java.util.Map asJavaMap(scala.collection.Map m)
    {
        return mapAsJavaMap(m);
    }

    /**
     * @deprecated Method asScalaIterable is deprecated
     */

    public Iterable asScalaIterable(Iterable i)
    {
        return iterableAsScalaIterable(i);
    }

    /**
     * @deprecated Method asScalaIterable is deprecated
     */

    public Iterable asScalaIterable(Collection i)
    {
        return collectionAsScalaIterable(i);
    }

    /**
     * @deprecated Method asScalaMap is deprecated
     */

    public Map asScalaMap(java.util.Map m)
    {
        return mapAsScalaMap(m);
    }

    /**
     * @deprecated Method asScalaMap is deprecated
     */

    public Map asScalaMap(Properties p)
    {
        return propertiesAsScalaMap(p);
    }

    private JavaConversions$()
    {
        scala.collection.convert.LowPriorityWrapAsScala.class.$init$(this);
        scala.collection.convert.WrapAsScala.class.$init$(this);
        scala.collection.convert.WrapAsJava.class.$init$(this);
        DictionaryWrapper = Wrappers$.MODULE$.DictionaryWrapper();
        IterableWrapper = Wrappers$.MODULE$.IterableWrapper();
        IteratorWrapper = Wrappers$.MODULE$.IteratorWrapper();
        JCollectionWrapper = Wrappers$.MODULE$.JCollectionWrapper();
        JConcurrentMapWrapper = Wrappers$.MODULE$.JConcurrentMapWrapper();
        JDictionaryWrapper = Wrappers$.MODULE$.JDictionaryWrapper();
        JEnumerationWrapper = Wrappers$.MODULE$.JEnumerationWrapper();
        JIterableWrapper = Wrappers$.MODULE$.JIterableWrapper();
        JIteratorWrapper = Wrappers$.MODULE$.JIteratorWrapper();
        JListWrapper = Wrappers$.MODULE$.JListWrapper();
        JMapWrapper = Wrappers$.MODULE$.JMapWrapper();
        JPropertiesWrapper = Wrappers$.MODULE$.JPropertiesWrapper();
        JSetWrapper = Wrappers$.MODULE$.JSetWrapper();
        MutableBufferWrapper = Wrappers$.MODULE$.MutableBufferWrapper();
        MutableMapWrapper = Wrappers$.MODULE$.MutableMapWrapper();
        MutableSeqWrapper = Wrappers$.MODULE$.MutableSeqWrapper();
        MutableSetWrapper = Wrappers$.MODULE$.MutableSetWrapper();
        SeqWrapper = Wrappers$.MODULE$.SeqWrapper();
    }

    public static final JavaConversions$ MODULE$ = this;
    private final scala.collection.convert.Wrappers.DictionaryWrapper. DictionaryWrapper;
    private final scala.collection.convert.Wrappers.IterableWrapper. IterableWrapper;
    private final scala.collection.convert.Wrappers.IteratorWrapper. IteratorWrapper;
    private final scala.collection.convert.Wrappers.JCollectionWrapper. JCollectionWrapper;
    private final scala.collection.convert.Wrappers.JConcurrentMapWrapper. JConcurrentMapWrapper;
    private final scala.collection.convert.Wrappers.JDictionaryWrapper. JDictionaryWrapper;
    private final scala.collection.convert.Wrappers.JEnumerationWrapper. JEnumerationWrapper;
    private final scala.collection.convert.Wrappers.JIterableWrapper. JIterableWrapper;
    private final scala.collection.convert.Wrappers.JIteratorWrapper. JIteratorWrapper;
    private final scala.collection.convert.Wrappers.JListWrapper. JListWrapper;
    private final scala.collection.convert.Wrappers.JMapWrapper. JMapWrapper;
    private final scala.collection.convert.Wrappers.JPropertiesWrapper. JPropertiesWrapper;
    private final scala.collection.convert.Wrappers.JSetWrapper. JSetWrapper;
    private final scala.collection.convert.Wrappers.MutableBufferWrapper. MutableBufferWrapper;
    private final scala.collection.convert.Wrappers.MutableMapWrapper. MutableMapWrapper;
    private final scala.collection.convert.Wrappers.MutableSeqWrapper. MutableSeqWrapper;
    private final scala.collection.convert.Wrappers.MutableSetWrapper. MutableSetWrapper;
    private final scala.collection.convert.Wrappers.SeqWrapper. SeqWrapper;

    static 
    {
        new JavaConversions$();
    }
}
