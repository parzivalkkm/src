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
import java.util.Properties;
import scala.collection.concurrent.Map;
import scala.collection.convert.Decorators;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.ConcurrentMap;
import scala.collection.mutable.Seq;
import scala.collection.mutable.Set;

// Referenced classes of package scala.collection:
//            JavaConverters$, Map, Set, Seq, 
//            Iterable, Iterator

public final class JavaConverters
{

    public static scala.collection.convert.Decorators.AsJava mapAsJavaConcurrentMapConverter(Map map)
    {
        return JavaConverters$.MODULE$.mapAsJavaConcurrentMapConverter(map);
    }

    public static scala.collection.convert.Decorators.AsJava asJavaConcurrentMapConverter(ConcurrentMap concurrentmap)
    {
        return JavaConverters$.MODULE$.asJavaConcurrentMapConverter(concurrentmap);
    }

    public static scala.collection.convert.Decorators.AsJava mapAsJavaMapConverter(scala.collection.Map map)
    {
        return JavaConverters$.MODULE$.mapAsJavaMapConverter(map);
    }

    public static scala.collection.convert.Decorators.AsJavaDictionary asJavaDictionaryConverter(scala.collection.mutable.Map map)
    {
        return JavaConverters$.MODULE$.asJavaDictionaryConverter(map);
    }

    public static scala.collection.convert.Decorators.AsJava mutableMapAsJavaMapConverter(scala.collection.mutable.Map map)
    {
        return JavaConverters$.MODULE$.mutableMapAsJavaMapConverter(map);
    }

    public static scala.collection.convert.Decorators.AsJava setAsJavaSetConverter(scala.collection.Set set)
    {
        return JavaConverters$.MODULE$.setAsJavaSetConverter(set);
    }

    public static scala.collection.convert.Decorators.AsJava mutableSetAsJavaSetConverter(Set set)
    {
        return JavaConverters$.MODULE$.mutableSetAsJavaSetConverter(set);
    }

    public static scala.collection.convert.Decorators.AsJava seqAsJavaListConverter(scala.collection.Seq seq)
    {
        return JavaConverters$.MODULE$.seqAsJavaListConverter(seq);
    }

    public static scala.collection.convert.Decorators.AsJava mutableSeqAsJavaListConverter(Seq seq)
    {
        return JavaConverters$.MODULE$.mutableSeqAsJavaListConverter(seq);
    }

    public static scala.collection.convert.Decorators.AsJava bufferAsJavaListConverter(Buffer buffer)
    {
        return JavaConverters$.MODULE$.bufferAsJavaListConverter(buffer);
    }

    public static scala.collection.convert.Decorators.AsJavaCollection asJavaCollectionConverter(Iterable iterable)
    {
        return JavaConverters$.MODULE$.asJavaCollectionConverter(iterable);
    }

    public static scala.collection.convert.Decorators.AsJava asJavaIterableConverter(Iterable iterable)
    {
        return JavaConverters$.MODULE$.asJavaIterableConverter(iterable);
    }

    public static scala.collection.convert.Decorators.AsJavaEnumeration asJavaEnumerationConverter(scala.collection.Iterator iterator)
    {
        return JavaConverters$.MODULE$.asJavaEnumerationConverter(iterator);
    }

    public static scala.collection.convert.Decorators.AsJava asJavaIteratorConverter(scala.collection.Iterator iterator)
    {
        return JavaConverters$.MODULE$.asJavaIteratorConverter(iterator);
    }

    public static scala.collection.convert.Decorators.AsScala propertiesAsScalaMapConverter(Properties properties)
    {
        return JavaConverters$.MODULE$.propertiesAsScalaMapConverter(properties);
    }

    public static scala.collection.convert.Decorators.AsScala dictionaryAsScalaMapConverter(Dictionary dictionary)
    {
        return JavaConverters$.MODULE$.dictionaryAsScalaMapConverter(dictionary);
    }

    public static scala.collection.convert.Decorators.AsScala mapAsScalaConcurrentMapConverter(java.util.concurrent.ConcurrentMap concurrentmap)
    {
        return JavaConverters$.MODULE$.mapAsScalaConcurrentMapConverter(concurrentmap);
    }

    public static scala.collection.convert.Decorators.AsScala asScalaConcurrentMapConverter(java.util.concurrent.ConcurrentMap concurrentmap)
    {
        return JavaConverters$.MODULE$.asScalaConcurrentMapConverter(concurrentmap);
    }

    public static scala.collection.convert.Decorators.AsScala mapAsScalaMapConverter(java.util.Map map)
    {
        return JavaConverters$.MODULE$.mapAsScalaMapConverter(map);
    }

    public static scala.collection.convert.Decorators.AsScala asScalaSetConverter(java.util.Set set)
    {
        return JavaConverters$.MODULE$.asScalaSetConverter(set);
    }

    public static scala.collection.convert.Decorators.AsScala asScalaBufferConverter(List list)
    {
        return JavaConverters$.MODULE$.asScalaBufferConverter(list);
    }

    public static scala.collection.convert.Decorators.AsScala collectionAsScalaIterableConverter(Collection collection)
    {
        return JavaConverters$.MODULE$.collectionAsScalaIterableConverter(collection);
    }

    public static scala.collection.convert.Decorators.AsScala iterableAsScalaIterableConverter(Iterable iterable)
    {
        return JavaConverters$.MODULE$.iterableAsScalaIterableConverter(iterable);
    }

    public static scala.collection.convert.Decorators.AsScala enumerationAsScalaIteratorConverter(Enumeration enumeration)
    {
        return JavaConverters$.MODULE$.enumerationAsScalaIteratorConverter(enumeration);
    }

    public static scala.collection.convert.Decorators.AsScala asScalaIteratorConverter(Iterator iterator)
    {
        return JavaConverters$.MODULE$.asScalaIteratorConverter(iterator);
    }

    public static scala.collection.convert.Decorators.AsScala asScalaMapConverter(Properties properties)
    {
        return JavaConverters$.MODULE$.asScalaMapConverter(properties);
    }

    public static scala.collection.convert.Decorators.AsScala asScalaMapConverter(java.util.Map map)
    {
        return JavaConverters$.MODULE$.asScalaMapConverter(map);
    }

    public static scala.collection.convert.Decorators.AsScala asScalaIterableConverter(Collection collection)
    {
        return JavaConverters$.MODULE$.asScalaIterableConverter(collection);
    }

    public static scala.collection.convert.Decorators.AsScala asScalaIterableConverter(Iterable iterable)
    {
        return JavaConverters$.MODULE$.asScalaIterableConverter(iterable);
    }

    public static scala.collection.convert.Decorators.AsJava asJavaMapConverter(scala.collection.Map map)
    {
        return JavaConverters$.MODULE$.asJavaMapConverter(map);
    }

    public static scala.collection.convert.Decorators.AsJava asJavaMapConverter(scala.collection.mutable.Map map)
    {
        return JavaConverters$.MODULE$.asJavaMapConverter(map);
    }

    public static scala.collection.convert.Decorators.AsJava asJavaSetConverter(scala.collection.Set set)
    {
        return JavaConverters$.MODULE$.asJavaSetConverter(set);
    }

    public static scala.collection.convert.Decorators.AsJava asJavaSetConverter(Set set)
    {
        return JavaConverters$.MODULE$.asJavaSetConverter(set);
    }

    public static scala.collection.convert.Decorators.AsJava asJavaListConverter(scala.collection.Seq seq)
    {
        return JavaConverters$.MODULE$.asJavaListConverter(seq);
    }

    public static scala.collection.convert.Decorators.AsJava asJavaListConverter(Seq seq)
    {
        return JavaConverters$.MODULE$.asJavaListConverter(seq);
    }

    public static scala.collection.convert.Decorators.AsJava asJavaListConverter(Buffer buffer)
    {
        return JavaConverters$.MODULE$.asJavaListConverter(buffer);
    }
}
