// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValidationException.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.immutable.*;
import scala.collection.mutable.StringBuilder;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.xml.dtd:
//            MakeValidationException$, ValidationException

public final class MakeValidationException
{

    public static ValidationException fromMissingAttribute(String s, String s1)
    {
        return MakeValidationException$.MODULE$.fromMissingAttribute(s, s1);
    }

    public static ValidationException fromMissingAttribute(Set set)
    {
        return MakeValidationException$.MODULE$.fromMissingAttribute(set);
    }

    public static ValidationException fromUndefinedAttribute(String s)
    {
        return MakeValidationException$.MODULE$.fromUndefinedAttribute(s);
    }

    public static ValidationException fromUndefinedElement(String s)
    {
        return MakeValidationException$.MODULE$.fromUndefinedElement(s);
    }

    public static ValidationException fromNonEmptyElement()
    {
        return MakeValidationException$.MODULE$.fromNonEmptyElement();
    }

    public static ValidationException fromFixedAttribute(String s, String s1, String s2)
    {
        return MakeValidationException$.MODULE$.fromFixedAttribute(s, s1, s2);
    }

    // Unreferenced inner class scala/xml/dtd/MakeValidationException$$anonfun$fromMissingAttribute$1

/* anonymous class */
    public static class .anonfun.fromMissingAttribute._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final StringBuilder apply(String k)
        {
            Predef$ predef$ = Predef$.MODULE$;
            return sb$1.append((new StringOps("'%s'")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
                k
            })))));
        }

        public final volatile Object apply(Object v1)
        {
            return apply((String)v1);
        }

        public static final long serialVersionUID = 0L;
        private final StringBuilder sb$1;

            public 
            {
                this.sb$1 = sb$1;
                super();
            }
    }

}
