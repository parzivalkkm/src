// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParIterable.scala

package scala.collection.parallel;

import scala.collection.GenIterable;
import scala.collection.generic.GenericCompanion;
import scala.collection.generic.GenericParTemplate;

// Referenced classes of package scala.collection.parallel:
//            ParIterableLike

public interface ParIterable
    extends GenIterable, GenericParTemplate, ParIterableLike
{

    public abstract GenericCompanion companion();

    public abstract String stringPrefix();
}
