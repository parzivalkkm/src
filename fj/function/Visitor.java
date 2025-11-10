// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Visitor.java

package fj.function;

import fj.*;
import fj.data.List;
import fj.data.Option;

public final class Visitor
{

    private Visitor()
    {
        throw new UnsupportedOperationException();
    }

    public static Object findFirst(List values, P1 def)
    {
        return ((Option)Monoid.firstOptionMonoid().sumLeft(values)).orSome(def);
    }

    public static Object nullablefindFirst(List values, P1 def)
    {
        return findFirst(values.map(Option.fromNull()), def);
    }

    public static Object visitor(List visitors, P1 def, Object value)
    {
        return findFirst(visitors.map(Function.apply(value)), def);
    }

    public static Object nullableVisitor(List visitors, P1 def, Object value)
    {
        return visitor(visitors.map(new F() {

            public F f(F k)
            {
                return Function.compose(Option.fromNull(), k);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

        }
), def, value);
    }

    public static F association(List x, Equal eq)
    {
        return Function.curry(new F2(eq, x) {

            public Object f(Object def, Object a)
            {
                return List.lookup(eq, x, a).orSome(def);
            }

            final Equal val$eq;
            final List val$x;

            
            {
                eq = equal;
                x = list;
                super();
            }
        }
);
    }

    public static F associationLazy(List x, Equal eq)
    {
        return Function.curry(new F2(eq, x) {

            public Object f(P1 def, Object a)
            {
                return List.lookup(eq, x, a).orSome(def);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((P1)obj, obj1);
            }

            final Equal val$eq;
            final List val$x;

            
            {
                eq = equal;
                x = list;
                super();
            }
        }
);
    }
}
