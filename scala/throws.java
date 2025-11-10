// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   throws.scala

package scala;

import scala.annotation.Annotation;
import scala.annotation.StaticAnnotation;

// Referenced classes of package scala:
//            throws$

public class throws extends Annotation
    implements StaticAnnotation
{

    public static String $lessinit$greater$default$1()
    {
        return throws$.MODULE$.$lessinit$greater$default$1();
    }

    public throws(String cause)
    {
    }

    public throws(Class clazz)
    {
        this(throws$.MODULE$.$lessinit$greater$default$1());
    }
}
