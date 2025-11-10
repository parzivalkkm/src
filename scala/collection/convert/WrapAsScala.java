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
//            LowPriorityWrapAsScala

public interface WrapAsScala
    extends LowPriorityWrapAsScala
{

    public abstract scala.collection.Iterator asScalaIterator(Iterator iterator);

    public abstract scala.collection.Iterator enumerationAsScalaIterator(Enumeration enumeration);

    public abstract Iterable iterableAsScalaIterable(Iterable iterable);

    public abstract Iterable collectionAsScalaIterable(Collection collection);

    public abstract Buffer asScalaBuffer(List list);

    public abstract scala.collection.mutable.Set asScalaSet(Set set);

    public abstract scala.collection.mutable.Map mapAsScalaMap(Map map);

    /**
     * @deprecated Method asScalaConcurrentMap is deprecated
     */

    public abstract scala.collection.mutable.ConcurrentMap asScalaConcurrentMap(ConcurrentMap concurrentmap);

    public abstract scala.collection.concurrent.Map mapAsScalaConcurrentMap(ConcurrentMap concurrentmap);

    public abstract scala.collection.mutable.Map dictionaryAsScalaMap(Dictionary dictionary);

    public abstract scala.collection.mutable.Map propertiesAsScalaMap(Properties properties);
}
