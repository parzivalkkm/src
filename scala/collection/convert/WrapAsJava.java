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

public interface WrapAsJava
{

    public abstract java.util.Iterator asJavaIterator(Iterator iterator);

    public abstract Enumeration asJavaEnumeration(Iterator iterator);

    public abstract Iterable asJavaIterable(Iterable iterable);

    public abstract Collection asJavaCollection(Iterable iterable);

    public abstract List bufferAsJavaList(Buffer buffer);

    public abstract List mutableSeqAsJavaList(Seq seq);

    public abstract List seqAsJavaList(scala.collection.Seq seq);

    public abstract java.util.Set mutableSetAsJavaSet(Set set);

    public abstract java.util.Set setAsJavaSet(scala.collection.Set set);

    public abstract java.util.Map mutableMapAsJavaMap(Map map);

    public abstract Dictionary asJavaDictionary(Map map);

    public abstract java.util.Map mapAsJavaMap(scala.collection.Map map);

    /**
     * @deprecated Method asJavaConcurrentMap is deprecated
     */

    public abstract java.util.concurrent.ConcurrentMap asJavaConcurrentMap(ConcurrentMap concurrentmap);

    public abstract java.util.concurrent.ConcurrentMap mapAsJavaConcurrentMap(scala.collection.concurrent.Map map);
}
