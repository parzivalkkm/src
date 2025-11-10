// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   deprecated.scala

package scala;

import scala.annotation.Annotation;
import scala.annotation.StaticAnnotation;

// Referenced classes of package scala:
//            deprecated$

public class deprecated extends Annotation
    implements StaticAnnotation
{

    public static String $lessinit$greater$default$2()
    {
        return deprecated$.MODULE$.$lessinit$greater$default$2();
    }

    public static String $lessinit$greater$default$1()
    {
        return deprecated$.MODULE$.$lessinit$greater$default$1();
    }

    public deprecated(String message, String since)
    {
    }
}
