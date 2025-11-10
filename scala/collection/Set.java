// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Set.scala

package scala.collection;

import scala.collection.generic.GenericCompanion;

// Referenced classes of package scala.collection:
//            Iterable, GenSet, SetLike

public interface Set
    extends Iterable, GenSet, SetLike
{

    public abstract GenericCompanion companion();

    public abstract Set seq();
}
