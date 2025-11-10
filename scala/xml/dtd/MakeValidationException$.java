// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValidationException.scala

package scala.xml.dtd;

import scala.*;
import scala.collection.immutable.*;
import scala.collection.mutable.StringBuilder;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;

// Referenced classes of package scala.xml.dtd:
//            ValidationException

public final class MakeValidationException$
{

    public ValidationException fromFixedAttribute(String k, String value, String actual)
    {
        return new ValidationException((new StringBuilder()).append("value of attribute ").append(k).append(" FIXED to \"").append(value).append("\", but document tries \"").append(actual).append("\"").toString());
    }

    public ValidationException fromNonEmptyElement()
    {
        return new ValidationException("element should be *empty*");
    }

    public ValidationException fromUndefinedElement(String label)
    {
        return new ValidationException((new StringBuilder()).append("element \"").append(label).append("\" not allowed here").toString());
    }

    public ValidationException fromUndefinedAttribute(String key)
    {
        return new ValidationException((new StringBuilder()).append("attribute ").append(key).append(" not allowed here").toString());
    }

    public ValidationException fromMissingAttribute(Set allKeys)
    {
        StringBuilder sb = new StringBuilder("missing value for REQUIRED attribute");
        Object _tmp = allKeys.size() <= 1 ? BoxedUnit.UNIT : sb.append('s');
        allKeys.foreach(new Serializable(sb) {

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
);
        return new ValidationException(sb.toString());
    }

    public ValidationException fromMissingAttribute(String key, String tpe)
    {
        Predef$ predef$ = Predef$.MODULE$;
        return new ValidationException((new StringOps("missing value for REQUIRED attribute %s of type %s")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            key, tpe
        })))));
    }

    private MakeValidationException$()
    {
    }

    public static final MakeValidationException$ MODULE$ = this;

    static 
    {
        new MakeValidationException$();
    }
}
