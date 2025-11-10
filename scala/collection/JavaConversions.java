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
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import scala.collection.convert.Wrappers;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.Map;
import scala.collection.mutable.Seq;

// Referenced classes of package scala.collection:
//            JavaConversions$, Iterable, Iterator, Map, 
//            Set, Seq

public final class JavaConversions
{

    public static scala.collection.mutable.ConcurrentMap mapAsScalaDeprecatedConcurrentMap(ConcurrentMap concurrentmap)
    {
        return JavaConversions$.MODULE$.mapAsScalaDeprecatedConcurrentMap(concurrentmap);
    }

    public static Map propertiesAsScalaMap(Properties properties)
    {
        return JavaConversions$.MODULE$.propertiesAsScalaMap(properties);
    }

    public static Map dictionaryAsScalaMap(Dictionary dictionary)
    {
        return JavaConversions$.MODULE$.dictionaryAsScalaMap(dictionary);
    }

    public static scala.collection.concurrent.Map mapAsScalaConcurrentMap(ConcurrentMap concurrentmap)
    {
        return JavaConversions$.MODULE$.mapAsScalaConcurrentMap(concurrentmap);
    }

    public static scala.collection.mutable.ConcurrentMap asScalaConcurrentMap(ConcurrentMap concurrentmap)
    {
        return JavaConversions$.MODULE$.asScalaConcurrentMap(concurrentmap);
    }

    public static Map mapAsScalaMap(java.util.Map map)
    {
        return JavaConversions$.MODULE$.mapAsScalaMap(map);
    }

    public static scala.collection.mutable.Set asScalaSet(Set set)
    {
        return JavaConversions$.MODULE$.asScalaSet(set);
    }

    public static Buffer asScalaBuffer(List list)
    {
        return JavaConversions$.MODULE$.asScalaBuffer(list);
    }

    public static Iterable collectionAsScalaIterable(Collection collection)
    {
        return JavaConversions$.MODULE$.collectionAsScalaIterable(collection);
    }

    public static Iterable iterableAsScalaIterable(Iterable iterable)
    {
        return JavaConversions$.MODULE$.iterableAsScalaIterable(iterable);
    }

    public static scala.collection.Iterator enumerationAsScalaIterator(Enumeration enumeration)
    {
        return JavaConversions$.MODULE$.enumerationAsScalaIterator(enumeration);
    }

    public static scala.collection.Iterator asScalaIterator(Iterator iterator)
    {
        return JavaConversions$.MODULE$.asScalaIterator(iterator);
    }

    public static ConcurrentMap mapAsJavaConcurrentMap(scala.collection.concurrent.Map map)
    {
        return JavaConversions$.MODULE$.mapAsJavaConcurrentMap(map);
    }

    public static ConcurrentMap asJavaConcurrentMap(scala.collection.mutable.ConcurrentMap concurrentmap)
    {
        return JavaConversions$.MODULE$.asJavaConcurrentMap(concurrentmap);
    }

    public static java.util.Map mapAsJavaMap(scala.collection.Map map)
    {
        return JavaConversions$.MODULE$.mapAsJavaMap(map);
    }

    public static Dictionary asJavaDictionary(Map map)
    {
        return JavaConversions$.MODULE$.asJavaDictionary(map);
    }

    public static java.util.Map mutableMapAsJavaMap(Map map)
    {
        return JavaConversions$.MODULE$.mutableMapAsJavaMap(map);
    }

    public static Set setAsJavaSet(scala.collection.Set set)
    {
        return JavaConversions$.MODULE$.setAsJavaSet(set);
    }

    public static Set mutableSetAsJavaSet(scala.collection.mutable.Set set)
    {
        return JavaConversions$.MODULE$.mutableSetAsJavaSet(set);
    }

    public static List seqAsJavaList(scala.collection.Seq seq)
    {
        return JavaConversions$.MODULE$.seqAsJavaList(seq);
    }

    public static List mutableSeqAsJavaList(Seq seq)
    {
        return JavaConversions$.MODULE$.mutableSeqAsJavaList(seq);
    }

    public static List bufferAsJavaList(Buffer buffer)
    {
        return JavaConversions$.MODULE$.bufferAsJavaList(buffer);
    }

    public static Collection asJavaCollection(Iterable iterable)
    {
        return JavaConversions$.MODULE$.asJavaCollection(iterable);
    }

    public static Iterable asJavaIterable(Iterable iterable)
    {
        return JavaConversions$.MODULE$.asJavaIterable(iterable);
    }

    public static Enumeration asJavaEnumeration(scala.collection.Iterator iterator)
    {
        return JavaConversions$.MODULE$.asJavaEnumeration(iterator);
    }

    public static Iterator asJavaIterator(scala.collection.Iterator iterator)
    {
        return JavaConversions$.MODULE$.asJavaIterator(iterator);
    }

    public static Map asScalaMap(Properties properties)
    {
        return JavaConversions$.MODULE$.asScalaMap(properties);
    }

    public static Map asScalaMap(java.util.Map map)
    {
        return JavaConversions$.MODULE$.asScalaMap(map);
    }

    public static Iterable asScalaIterable(Collection collection)
    {
        return JavaConversions$.MODULE$.asScalaIterable(collection);
    }

    public static Iterable asScalaIterable(Iterable iterable)
    {
        return JavaConversions$.MODULE$.asScalaIterable(iterable);
    }

    public static java.util.Map asJavaMap(scala.collection.Map map)
    {
        return JavaConversions$.MODULE$.asJavaMap(map);
    }

    public static java.util.Map asJavaMap(Map map)
    {
        return JavaConversions$.MODULE$.asJavaMap(map);
    }

    public static Set asJavaSet(scala.collection.Set set)
    {
        return JavaConversions$.MODULE$.asJavaSet(set);
    }

    public static Set asJavaSet(scala.collection.mutable.Set set)
    {
        return JavaConversions$.MODULE$.asJavaSet(set);
    }

    public static List asJavaList(scala.collection.Seq seq)
    {
        return JavaConversions$.MODULE$.asJavaList(seq);
    }

    public static List asJavaList(Seq seq)
    {
        return JavaConversions$.MODULE$.asJavaList(seq);
    }

    public static List asJavaList(Buffer buffer)
    {
        return JavaConversions$.MODULE$.asJavaList(buffer);
    }

    public static scala.collection.convert.Wrappers.SeqWrapper. SeqWrapper()
    {
        return JavaConversions$.MODULE$.SeqWrapper();
    }

    public static scala.collection.convert.Wrappers.MutableSetWrapper. MutableSetWrapper()
    {
        return JavaConversions$.MODULE$.MutableSetWrapper();
    }

    public static scala.collection.convert.Wrappers.MutableSeqWrapper. MutableSeqWrapper()
    {
        return JavaConversions$.MODULE$.MutableSeqWrapper();
    }

    public static scala.collection.convert.Wrappers.MutableMapWrapper. MutableMapWrapper()
    {
        return JavaConversions$.MODULE$.MutableMapWrapper();
    }

    public static scala.collection.convert.Wrappers.MutableBufferWrapper. MutableBufferWrapper()
    {
        return JavaConversions$.MODULE$.MutableBufferWrapper();
    }

    public static scala.collection.convert.Wrappers.JSetWrapper. JSetWrapper()
    {
        return JavaConversions$.MODULE$.JSetWrapper();
    }

    public static scala.collection.convert.Wrappers.JPropertiesWrapper. JPropertiesWrapper()
    {
        return JavaConversions$.MODULE$.JPropertiesWrapper();
    }

    public static scala.collection.convert.Wrappers.JMapWrapper. JMapWrapper()
    {
        return JavaConversions$.MODULE$.JMapWrapper();
    }

    public static scala.collection.convert.Wrappers.JListWrapper. JListWrapper()
    {
        return JavaConversions$.MODULE$.JListWrapper();
    }

    public static scala.collection.convert.Wrappers.JIteratorWrapper. JIteratorWrapper()
    {
        return JavaConversions$.MODULE$.JIteratorWrapper();
    }

    public static scala.collection.convert.Wrappers.JIterableWrapper. JIterableWrapper()
    {
        return JavaConversions$.MODULE$.JIterableWrapper();
    }

    public static scala.collection.convert.Wrappers.JEnumerationWrapper. JEnumerationWrapper()
    {
        return JavaConversions$.MODULE$.JEnumerationWrapper();
    }

    public static scala.collection.convert.Wrappers.JDictionaryWrapper. JDictionaryWrapper()
    {
        return JavaConversions$.MODULE$.JDictionaryWrapper();
    }

    public static scala.collection.convert.Wrappers.JConcurrentMapWrapper. JConcurrentMapWrapper()
    {
        return JavaConversions$.MODULE$.JConcurrentMapWrapper();
    }

    public static scala.collection.convert.Wrappers.JCollectionWrapper. JCollectionWrapper()
    {
        return JavaConversions$.MODULE$.JCollectionWrapper();
    }

    public static scala.collection.convert.Wrappers.IteratorWrapper. IteratorWrapper()
    {
        return JavaConversions$.MODULE$.IteratorWrapper();
    }

    public static scala.collection.convert.Wrappers.IterableWrapper. IterableWrapper()
    {
        return JavaConversions$.MODULE$.IterableWrapper();
    }

    public static scala.collection.convert.Wrappers.DictionaryWrapper. DictionaryWrapper()
    {
        return JavaConversions$.MODULE$.DictionaryWrapper();
    }
}
