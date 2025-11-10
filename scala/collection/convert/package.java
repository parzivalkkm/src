// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection.convert;

import java.util.Collection;
import java.util.Dictionary;
import java.util.Enumeration;
import java.util.List;
import java.util.Properties;
import scala.collection.Iterable;
import scala.collection.Iterator;
import scala.collection.mutable.Buffer;
import scala.collection.mutable.ConcurrentMap;
import scala.collection.mutable.Map;
import scala.collection.mutable.Seq;
import scala.collection.mutable.Set;

// Referenced classes of package scala.collection.convert:
//            package$, WrapAsJava, WrapAsScala, DecorateAsJava, 
//            DecorateAsScala, Decorators

public final class package
{

    public static WrapAsJava wrapAll()
    {
        return package$.MODULE$.wrapAll();
    }

    public static WrapAsScala wrapAsScala()
    {
        return package$.MODULE$.wrapAsScala();
    }

    public static WrapAsJava wrapAsJava()
    {
        return package$.MODULE$.wrapAsJava();
    }

    public static DecorateAsJava decorateAll()
    {
        return package$.MODULE$.decorateAll();
    }

    public static DecorateAsScala decorateAsScala()
    {
        return package$.MODULE$.decorateAsScala();
    }

    public static DecorateAsJava decorateAsJava()
    {
        return package$.MODULE$.decorateAsJava();
    }

    // Unreferenced inner class scala/collection/convert/package$$anon$4

/* anonymous class */
    public static class .anon._cls4
        implements DecorateAsJava
    {

        public Decorators.AsJava asJavaIteratorConverter(Iterator i)
        {
            return DecorateAsJava.class.asJavaIteratorConverter(this, i);
        }

        public Decorators.AsJavaEnumeration asJavaEnumerationConverter(Iterator i)
        {
            return DecorateAsJava.class.asJavaEnumerationConverter(this, i);
        }

        public Decorators.AsJava asJavaIterableConverter(Iterable i)
        {
            return DecorateAsJava.class.asJavaIterableConverter(this, i);
        }

        public Decorators.AsJavaCollection asJavaCollectionConverter(Iterable i)
        {
            return DecorateAsJava.class.asJavaCollectionConverter(this, i);
        }

        public Decorators.AsJava bufferAsJavaListConverter(Buffer b)
        {
            return DecorateAsJava.class.bufferAsJavaListConverter(this, b);
        }

        public Decorators.AsJava mutableSeqAsJavaListConverter(Seq b)
        {
            return DecorateAsJava.class.mutableSeqAsJavaListConverter(this, b);
        }

        public Decorators.AsJava seqAsJavaListConverter(scala.collection.Seq b)
        {
            return DecorateAsJava.class.seqAsJavaListConverter(this, b);
        }

        public Decorators.AsJava mutableSetAsJavaSetConverter(Set s)
        {
            return DecorateAsJava.class.mutableSetAsJavaSetConverter(this, s);
        }

        public Decorators.AsJava setAsJavaSetConverter(scala.collection.Set s)
        {
            return DecorateAsJava.class.setAsJavaSetConverter(this, s);
        }

        public Decorators.AsJava mutableMapAsJavaMapConverter(Map m)
        {
            return DecorateAsJava.class.mutableMapAsJavaMapConverter(this, m);
        }

        public Decorators.AsJavaDictionary asJavaDictionaryConverter(Map m)
        {
            return DecorateAsJava.class.asJavaDictionaryConverter(this, m);
        }

        public Decorators.AsJava mapAsJavaMapConverter(scala.collection.Map m)
        {
            return DecorateAsJava.class.mapAsJavaMapConverter(this, m);
        }

        /**
         * @deprecated Method asJavaConcurrentMapConverter is deprecated
         */

        public Decorators.AsJava asJavaConcurrentMapConverter(ConcurrentMap m)
        {
            return DecorateAsJava.class.asJavaConcurrentMapConverter(this, m);
        }

        public Decorators.AsJava mapAsJavaConcurrentMapConverter(scala.collection.concurrent.Map m)
        {
            return DecorateAsJava.class.mapAsJavaConcurrentMapConverter(this, m);
        }

            public 
            {
                DecorateAsJava.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/collection/convert/package$$anon$5

/* anonymous class */
    public static class .anon._cls5
        implements DecorateAsScala
    {

        public Decorators.AsScala asScalaIteratorConverter(java.util.Iterator i)
        {
            return DecorateAsScala.class.asScalaIteratorConverter(this, i);
        }

        public Decorators.AsScala enumerationAsScalaIteratorConverter(Enumeration i)
        {
            return DecorateAsScala.class.enumerationAsScalaIteratorConverter(this, i);
        }

        public Decorators.AsScala iterableAsScalaIterableConverter(Iterable i)
        {
            return DecorateAsScala.class.iterableAsScalaIterableConverter(this, i);
        }

        public Decorators.AsScala collectionAsScalaIterableConverter(Collection i)
        {
            return DecorateAsScala.class.collectionAsScalaIterableConverter(this, i);
        }

        public Decorators.AsScala asScalaBufferConverter(List l)
        {
            return DecorateAsScala.class.asScalaBufferConverter(this, l);
        }

        public Decorators.AsScala asScalaSetConverter(java.util.Set s)
        {
            return DecorateAsScala.class.asScalaSetConverter(this, s);
        }

        public Decorators.AsScala mapAsScalaMapConverter(java.util.Map m)
        {
            return DecorateAsScala.class.mapAsScalaMapConverter(this, m);
        }

        /**
         * @deprecated Method asScalaConcurrentMapConverter is deprecated
         */

        public Decorators.AsScala asScalaConcurrentMapConverter(java.util.concurrent.ConcurrentMap m)
        {
            return DecorateAsScala.class.asScalaConcurrentMapConverter(this, m);
        }

        public Decorators.AsScala mapAsScalaConcurrentMapConverter(java.util.concurrent.ConcurrentMap m)
        {
            return DecorateAsScala.class.mapAsScalaConcurrentMapConverter(this, m);
        }

        public Decorators.AsScala dictionaryAsScalaMapConverter(Dictionary p)
        {
            return DecorateAsScala.class.dictionaryAsScalaMapConverter(this, p);
        }

        public Decorators.AsScala propertiesAsScalaMapConverter(Properties p)
        {
            return DecorateAsScala.class.propertiesAsScalaMapConverter(this, p);
        }

            public 
            {
                DecorateAsScala.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/collection/convert/package$$anon$2

/* anonymous class */
    public static class .anon._cls2
        implements DecorateAsJava, DecorateAsScala
    {

        public Decorators.AsScala asScalaIteratorConverter(java.util.Iterator i)
        {
            return DecorateAsScala.class.asScalaIteratorConverter(this, i);
        }

        public Decorators.AsScala enumerationAsScalaIteratorConverter(Enumeration i)
        {
            return DecorateAsScala.class.enumerationAsScalaIteratorConverter(this, i);
        }

        public Decorators.AsScala iterableAsScalaIterableConverter(Iterable i)
        {
            return DecorateAsScala.class.iterableAsScalaIterableConverter(this, i);
        }

        public Decorators.AsScala collectionAsScalaIterableConverter(Collection i)
        {
            return DecorateAsScala.class.collectionAsScalaIterableConverter(this, i);
        }

        public Decorators.AsScala asScalaBufferConverter(List l)
        {
            return DecorateAsScala.class.asScalaBufferConverter(this, l);
        }

        public Decorators.AsScala asScalaSetConverter(java.util.Set s)
        {
            return DecorateAsScala.class.asScalaSetConverter(this, s);
        }

        public Decorators.AsScala mapAsScalaMapConverter(java.util.Map m)
        {
            return DecorateAsScala.class.mapAsScalaMapConverter(this, m);
        }

        /**
         * @deprecated Method asScalaConcurrentMapConverter is deprecated
         */

        public Decorators.AsScala asScalaConcurrentMapConverter(java.util.concurrent.ConcurrentMap m)
        {
            return DecorateAsScala.class.asScalaConcurrentMapConverter(this, m);
        }

        public Decorators.AsScala mapAsScalaConcurrentMapConverter(java.util.concurrent.ConcurrentMap m)
        {
            return DecorateAsScala.class.mapAsScalaConcurrentMapConverter(this, m);
        }

        public Decorators.AsScala dictionaryAsScalaMapConverter(Dictionary p)
        {
            return DecorateAsScala.class.dictionaryAsScalaMapConverter(this, p);
        }

        public Decorators.AsScala propertiesAsScalaMapConverter(Properties p)
        {
            return DecorateAsScala.class.propertiesAsScalaMapConverter(this, p);
        }

        public Decorators.AsJava asJavaIteratorConverter(Iterator i)
        {
            return DecorateAsJava.class.asJavaIteratorConverter(this, i);
        }

        public Decorators.AsJavaEnumeration asJavaEnumerationConverter(Iterator i)
        {
            return DecorateAsJava.class.asJavaEnumerationConverter(this, i);
        }

        public Decorators.AsJava asJavaIterableConverter(Iterable i)
        {
            return DecorateAsJava.class.asJavaIterableConverter(this, i);
        }

        public Decorators.AsJavaCollection asJavaCollectionConverter(Iterable i)
        {
            return DecorateAsJava.class.asJavaCollectionConverter(this, i);
        }

        public Decorators.AsJava bufferAsJavaListConverter(Buffer b)
        {
            return DecorateAsJava.class.bufferAsJavaListConverter(this, b);
        }

        public Decorators.AsJava mutableSeqAsJavaListConverter(Seq b)
        {
            return DecorateAsJava.class.mutableSeqAsJavaListConverter(this, b);
        }

        public Decorators.AsJava seqAsJavaListConverter(scala.collection.Seq b)
        {
            return DecorateAsJava.class.seqAsJavaListConverter(this, b);
        }

        public Decorators.AsJava mutableSetAsJavaSetConverter(Set s)
        {
            return DecorateAsJava.class.mutableSetAsJavaSetConverter(this, s);
        }

        public Decorators.AsJava setAsJavaSetConverter(scala.collection.Set s)
        {
            return DecorateAsJava.class.setAsJavaSetConverter(this, s);
        }

        public Decorators.AsJava mutableMapAsJavaMapConverter(Map m)
        {
            return DecorateAsJava.class.mutableMapAsJavaMapConverter(this, m);
        }

        public Decorators.AsJavaDictionary asJavaDictionaryConverter(Map m)
        {
            return DecorateAsJava.class.asJavaDictionaryConverter(this, m);
        }

        public Decorators.AsJava mapAsJavaMapConverter(scala.collection.Map m)
        {
            return DecorateAsJava.class.mapAsJavaMapConverter(this, m);
        }

        /**
         * @deprecated Method asJavaConcurrentMapConverter is deprecated
         */

        public Decorators.AsJava asJavaConcurrentMapConverter(ConcurrentMap m)
        {
            return DecorateAsJava.class.asJavaConcurrentMapConverter(this, m);
        }

        public Decorators.AsJava mapAsJavaConcurrentMapConverter(scala.collection.concurrent.Map m)
        {
            return DecorateAsJava.class.mapAsJavaConcurrentMapConverter(this, m);
        }

            public 
            {
                DecorateAsJava.class.$init$(this);
                DecorateAsScala.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/collection/convert/package$$anon$6

/* anonymous class */
    public static class .anon._cls6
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

            public 
            {
                WrapAsJava.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/collection/convert/package$$anon$3

/* anonymous class */
    public static class .anon._cls3
        implements WrapAsScala
    {

        public Iterator asScalaIterator(java.util.Iterator it)
        {
            return WrapAsScala.class.asScalaIterator(this, it);
        }

        public Iterator enumerationAsScalaIterator(Enumeration i)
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

        public Set asScalaSet(java.util.Set s)
        {
            return WrapAsScala.class.asScalaSet(this, s);
        }

        public Map mapAsScalaMap(java.util.Map m)
        {
            return WrapAsScala.class.mapAsScalaMap(this, m);
        }

        /**
         * @deprecated Method asScalaConcurrentMap is deprecated
         */

        public ConcurrentMap asScalaConcurrentMap(java.util.concurrent.ConcurrentMap m)
        {
            return WrapAsScala.class.asScalaConcurrentMap(this, m);
        }

        public scala.collection.concurrent.Map mapAsScalaConcurrentMap(java.util.concurrent.ConcurrentMap m)
        {
            return WrapAsScala.class.mapAsScalaConcurrentMap(this, m);
        }

        public Map dictionaryAsScalaMap(Dictionary p)
        {
            return WrapAsScala.class.dictionaryAsScalaMap(this, p);
        }

        public Map propertiesAsScalaMap(Properties p)
        {
            return WrapAsScala.class.propertiesAsScalaMap(this, p);
        }

        /**
         * @deprecated Method mapAsScalaDeprecatedConcurrentMap is deprecated
         */

        public ConcurrentMap mapAsScalaDeprecatedConcurrentMap(java.util.concurrent.ConcurrentMap m)
        {
            return LowPriorityWrapAsScala.class.mapAsScalaDeprecatedConcurrentMap(this, m);
        }

            public 
            {
                LowPriorityWrapAsScala.class.$init$(this);
                WrapAsScala.class.$init$(this);
            }
    }


    // Unreferenced inner class scala/collection/convert/package$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements WrapAsJava, WrapAsScala
    {

        public Iterator asScalaIterator(java.util.Iterator it)
        {
            return WrapAsScala.class.asScalaIterator(this, it);
        }

        public Iterator enumerationAsScalaIterator(Enumeration i)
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

        public Set asScalaSet(java.util.Set s)
        {
            return WrapAsScala.class.asScalaSet(this, s);
        }

        public Map mapAsScalaMap(java.util.Map m)
        {
            return WrapAsScala.class.mapAsScalaMap(this, m);
        }

        /**
         * @deprecated Method asScalaConcurrentMap is deprecated
         */

        public ConcurrentMap asScalaConcurrentMap(java.util.concurrent.ConcurrentMap m)
        {
            return WrapAsScala.class.asScalaConcurrentMap(this, m);
        }

        public scala.collection.concurrent.Map mapAsScalaConcurrentMap(java.util.concurrent.ConcurrentMap m)
        {
            return WrapAsScala.class.mapAsScalaConcurrentMap(this, m);
        }

        public Map dictionaryAsScalaMap(Dictionary p)
        {
            return WrapAsScala.class.dictionaryAsScalaMap(this, p);
        }

        public Map propertiesAsScalaMap(Properties p)
        {
            return WrapAsScala.class.propertiesAsScalaMap(this, p);
        }

        /**
         * @deprecated Method mapAsScalaDeprecatedConcurrentMap is deprecated
         */

        public ConcurrentMap mapAsScalaDeprecatedConcurrentMap(java.util.concurrent.ConcurrentMap m)
        {
            return LowPriorityWrapAsScala.class.mapAsScalaDeprecatedConcurrentMap(this, m);
        }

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

            public 
            {
                WrapAsJava.class.$init$(this);
                LowPriorityWrapAsScala.class.$init$(this);
                WrapAsScala.class.$init$(this);
            }
    }

}
