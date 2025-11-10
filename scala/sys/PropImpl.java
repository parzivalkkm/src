// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PropImpl.scala

package scala.sys;

import scala.*;
import scala.collection.immutable.StringLike;
import scala.collection.immutable.StringOps;
import scala.collection.mutable.Map;
import scala.collection.mutable.StringBuilder;
import scala.runtime.AbstractFunction0;

// Referenced classes of package scala.sys:
//            Prop, package$

public class PropImpl
    implements Prop
{

    public String key()
    {
        return key;
    }

    public Object value()
    {
        return isSet() ? valueFn.apply(get()) : zero();
    }

    public boolean isSet()
    {
        return underlying().contains(key());
    }

    public String set(String newValue)
    {
        String old = isSet() ? get() : null;
        underlying().update(key(), newValue);
        return old;
    }

    public Object setValue(Object newValue)
    {
        Object old = value();
        String _tmp = newValue != null ? set(String.valueOf(newValue)) : set(null);
        return old;
    }

    public String get()
    {
        return isSet() ? (String)underlying().getOrElse(key(), new Serializable() {

            public final String apply()
            {
                return "";
            }

            public final volatile Object apply()
            {
                return apply();
            }

            public static final long serialVersionUID = 0L;

        }
) : "";
    }

    public void clear()
    {
        underlying().$minus$eq(key());
    }

    public Option option()
    {
        return ((Option) (isSet() ? new Some(value()) : None$.MODULE$));
    }

    public Object or(Function0 alt)
    {
        return isSet() ? value() : alt.apply();
    }

    public Map underlying()
    {
        return package$.MODULE$.props();
    }

    public Object zero()
    {
        return null;
    }

    private String getString()
    {
        return isSet() ? (new StringBuilder()).append("currently: ").append(get()).toString() : "unset";
    }

    public String toString()
    {
        Predef$ predef$ = Predef$.MODULE$;
        return (new StringOps("%s (%s)")).format(Predef$.MODULE$.genericWrapArray(((Object) (new Object[] {
            key(), getString()
        }))));
    }

    public PropImpl(String key, Function1 valueFn)
    {
        this.key = key;
        this.valueFn = valueFn;
        super();
    }

    private final String key;
    private final Function1 valueFn;
}
