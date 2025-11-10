// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenMap.scala

package scala.collection;


// Referenced classes of package scala.collection:
//            GenMapLike, GenIterable, Map

public interface GenMap
    extends GenMapLike, GenIterable
{

    public abstract Map seq();

    public abstract GenMap updated(Object obj, Object obj1);
}
