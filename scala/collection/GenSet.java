// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenSet.scala

package scala.collection;

import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericSetTemplate;

// Referenced classes of package scala.collection:
//            GenSetLike, GenIterable, Set

public interface GenSet
    extends GenSetLike, GenIterable, GenericSetTemplate
{

    public abstract GenericCompanion companion();

    public abstract Set seq();
}
