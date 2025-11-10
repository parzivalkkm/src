// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   specialized.scala

package scala;

import scala.annotation.Annotation;
import scala.annotation.StaticAnnotation;
import scala.collection.Seq;

// Referenced classes of package scala:
//            Specializable$, Specializable

public class specialized extends Annotation
    implements StaticAnnotation
{

    public specialized(Specializable.SpecializedGroup group)
    {
    }

    public specialized(Seq types)
    {
        this(((Specializable.SpecializedGroup) (new Specializable.Group(types.toList()))));
    }

    public specialized()
    {
        this(((Specializable.SpecializedGroup) (Specializable$.MODULE$.Primitives())));
    }
}
