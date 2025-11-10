// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Set.scala

package scala.collection.mutable;

import scala.collection.generic.GenericCompanion;

// Referenced classes of package scala.collection.mutable:
//            Iterable, SetLike

public interface Set
    extends Iterable, scala.collection.Set, SetLike
{

    public abstract GenericCompanion companion();

    public abstract Set seq();
}
