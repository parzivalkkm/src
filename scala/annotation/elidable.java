// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   elidable.scala

package scala.annotation;

import scala.collection.immutable.Map;

// Referenced classes of package scala.annotation:
//            Annotation, StaticAnnotation, elidable$

public final class elidable extends Annotation
    implements StaticAnnotation
{

    public static Map byName()
    {
        return elidable$.MODULE$.byName();
    }

    public static int ASSERTION()
    {
        return elidable$.MODULE$.ASSERTION();
    }

    public static int MINIMUM()
    {
        return elidable$.MODULE$.MINIMUM();
    }

    public static int MAXIMUM()
    {
        return elidable$.MODULE$.MAXIMUM();
    }

    public static int OFF()
    {
        return elidable$.MODULE$.OFF();
    }

    public static int SEVERE()
    {
        return elidable$.MODULE$.SEVERE();
    }

    public static int WARNING()
    {
        return elidable$.MODULE$.WARNING();
    }

    public static int INFO()
    {
        return elidable$.MODULE$.INFO();
    }

    public static int CONFIG()
    {
        return elidable$.MODULE$.CONFIG();
    }

    public static int FINE()
    {
        return elidable$.MODULE$.FINE();
    }

    public static int FINER()
    {
        return elidable$.MODULE$.FINER();
    }

    public static int FINEST()
    {
        return elidable$.MODULE$.FINEST();
    }

    public static int ALL()
    {
        return elidable$.MODULE$.ALL();
    }

    public final int level()
    {
        return level;
    }

    public elidable(int level)
    {
        this.level = level;
        super();
    }

    private final int level;
}
