// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IterableForwarder.scala

package scala.collection.generic;

import scala.collection.*;

// Referenced classes of package scala.collection.generic:
//            TraversableForwarder

public interface IterableForwarder
    extends Iterable, TraversableForwarder
{

    public abstract Iterable underlying();

    public abstract Iterator iterator();

    public abstract boolean sameElements(GenIterable geniterable);
}
