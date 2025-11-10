// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SynchronizedBuffer.scala

package scala.collection.mutable;

import scala.collection.*;
import scala.collection.script.Message;

// Referenced classes of package scala.collection.mutable:
//            Buffer

public interface SynchronizedBuffer
    extends Buffer
{

    public abstract int scala$collection$mutable$SynchronizedBuffer$$super$length();

    public abstract Iterator scala$collection$mutable$SynchronizedBuffer$$super$iterator();

    public abstract Object scala$collection$mutable$SynchronizedBuffer$$super$apply(int i);

    public abstract SynchronizedBuffer scala$collection$mutable$SynchronizedBuffer$$super$$plus$eq(Object obj);

    public abstract Buffer scala$collection$mutable$SynchronizedBuffer$$super$$plus$plus(GenTraversableOnce gentraversableonce);

    public abstract SynchronizedBuffer scala$collection$mutable$SynchronizedBuffer$$super$$plus$plus$eq(TraversableOnce traversableonce);

    public abstract void scala$collection$mutable$SynchronizedBuffer$$super$appendAll(TraversableOnce traversableonce);

    public abstract SynchronizedBuffer scala$collection$mutable$SynchronizedBuffer$$super$$plus$eq$colon(Object obj);

    public abstract SynchronizedBuffer scala$collection$mutable$SynchronizedBuffer$$super$$plus$plus$eq$colon(TraversableOnce traversableonce);

    public abstract void scala$collection$mutable$SynchronizedBuffer$$super$prependAll(TraversableOnce traversableonce);

    public abstract void scala$collection$mutable$SynchronizedBuffer$$super$insertAll(int i, Traversable traversable);

    public abstract void scala$collection$mutable$SynchronizedBuffer$$super$update(int i, Object obj);

    public abstract Object scala$collection$mutable$SynchronizedBuffer$$super$remove(int i);

    public abstract void scala$collection$mutable$SynchronizedBuffer$$super$clear();

    public abstract void scala$collection$mutable$SynchronizedBuffer$$super$$less$less(Message message);

    public abstract Buffer scala$collection$mutable$SynchronizedBuffer$$super$clone();

    public abstract int scala$collection$mutable$SynchronizedBuffer$$super$hashCode();

    public abstract int length();

    public abstract Iterator iterator();

    public abstract Object apply(int i);

    public abstract SynchronizedBuffer $plus$eq(Object obj);

    public abstract Buffer $plus$plus(GenTraversableOnce gentraversableonce);

    public abstract SynchronizedBuffer $plus$plus$eq(TraversableOnce traversableonce);

    public abstract void append(Seq seq);

    public abstract void appendAll(TraversableOnce traversableonce);

    public abstract SynchronizedBuffer $plus$eq$colon(Object obj);

    public abstract SynchronizedBuffer $plus$plus$eq$colon(TraversableOnce traversableonce);

    public abstract void prepend(Seq seq);

    public abstract void prependAll(TraversableOnce traversableonce);

    public abstract void insert(int i, Seq seq);

    public abstract void insertAll(int i, Traversable traversable);

    public abstract void update(int i, Object obj);

    public abstract Object remove(int i);

    public abstract void clear();

    public abstract void $less$less(Message message);

    public abstract Buffer clone();

    public abstract int hashCode();
}
