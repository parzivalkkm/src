// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MapFactory.scala

package scala.collection.generic;

import scala.collection.Map;

// Referenced classes of package scala.collection.generic:
//            GenMapFactory

public abstract class MapFactory extends GenMapFactory
{

    public abstract Map empty();

    public MapFactory()
    {
    }
}
