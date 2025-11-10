// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Option.scala

package scala;

import scala.collection.Iterator;
import scala.collection.immutable.List;
import scala.runtime.Nothing$;
import scala.util.Either;

// Referenced classes of package scala:
//            None$, Option, Predef, Function0, 
//            PartialFunction, Function1

public final class None
{

    public static String toString()
    {
        return None$.MODULE$.toString();
    }

    public static int hashCode()
    {
        return None$.MODULE$.hashCode();
    }

    public static boolean canEqual(Object obj)
    {
        return None$.MODULE$.canEqual(obj);
    }

    public static Iterator productIterator()
    {
        return None$.MODULE$.productIterator();
    }

    public static Object productElement(int i)
    {
        return None$.MODULE$.productElement(i);
    }

    public static int productArity()
    {
        return None$.MODULE$.productArity();
    }

    public static String productPrefix()
    {
        return None$.MODULE$.productPrefix();
    }

    public static Nothing$ get()
    {
        return None$.MODULE$.get();
    }

    public static boolean isEmpty()
    {
        return None$.MODULE$.isEmpty();
    }

    public static Either toLeft(Function0 function0)
    {
        return None$.MODULE$.toLeft(function0);
    }

    public static Either toRight(Function0 function0)
    {
        return None$.MODULE$.toRight(function0);
    }

    public static List toList()
    {
        return None$.MODULE$.toList();
    }

    public static Iterator iterator()
    {
        return None$.MODULE$.iterator();
    }

    public static Option orElse(Function0 function0)
    {
        return None$.MODULE$.orElse(function0);
    }

    public static Option collect(PartialFunction partialfunction)
    {
        return None$.MODULE$.collect(partialfunction);
    }

    public static void foreach(Function1 function1)
    {
        None$.MODULE$.foreach(function1);
    }

    public static boolean forall(Function1 function1)
    {
        return None$.MODULE$.forall(function1);
    }

    public static boolean exists(Function1 function1)
    {
        return None$.MODULE$.exists(function1);
    }

    public static Option.WithFilter withFilter(Function1 function1)
    {
        return None$.MODULE$.withFilter(function1);
    }

    public static boolean nonEmpty()
    {
        return None$.MODULE$.nonEmpty();
    }

    public static Option filterNot(Function1 function1)
    {
        return None$.MODULE$.filterNot(function1);
    }

    public static Option filter(Function1 function1)
    {
        return None$.MODULE$.filter(function1);
    }

    public static Option flatten(Predef..less.colon.less less1)
    {
        return None$.MODULE$.flatten(less1);
    }

    public static Option flatMap(Function1 function1)
    {
        return None$.MODULE$.flatMap(function1);
    }

    public static Object fold(Function0 function0, Function1 function1)
    {
        return None$.MODULE$.fold(function0, function1);
    }

    public static Option map(Function1 function1)
    {
        return None$.MODULE$.map(function1);
    }

    public static Object orNull(Predef..less.colon.less less1)
    {
        return None$.MODULE$.orNull(less1);
    }

    public static Object getOrElse(Function0 function0)
    {
        return None$.MODULE$.getOrElse(function0);
    }

    public static boolean isDefined()
    {
        return None$.MODULE$.isDefined();
    }
}
