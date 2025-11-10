// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Option.java

package fj.data;

import fj.*;
import fj.function.Effect1;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

// Referenced classes of package fj.data:
//            Either, Validation, List, Stream, 
//            Array

public abstract class Option
    implements Iterable
{
    private static final class Some extends Option
    {

        public Object some()
        {
            return a;
        }

        public int hashCode()
        {
            int prime = 31;
            int result = 1;
            result = 31 * result + (a != null ? a.hashCode() : 0);
            return result;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            if(getClass() != obj.getClass())
                return false;
            Some other = (Some)obj;
            if(a == null)
            {
                if(other.a != null)
                    return false;
            } else
            if(!a.equals(other.a))
                return false;
            return true;
        }

        private final Object a;

        Some(Object a)
        {
            this.a = a;
        }
    }

    private static final class None extends Option
    {

        public Object some()
        {
            throw Bottom.error("some on None");
        }

        public int hashCode()
        {
            return 31;
        }

        public boolean equals(Object obj)
        {
            if(this == obj)
                return true;
            if(obj == null)
                return false;
            return getClass() == obj.getClass();
        }

        private None()
        {
        }

    }


    private Option()
    {
    }

    public String toString()
    {
        Show s = Show.anyShow();
        return Show.optionShow(s).showS(this);
    }

    public final Iterator iterator()
    {
        return toCollection().iterator();
    }

    public abstract Object some();

    public final boolean isSome()
    {
        return this instanceof Some;
    }

    public final boolean isNone()
    {
        return this instanceof None;
    }

    public static F isSome_()
    {
        return new F() {

            public Boolean f(Option a)
            {
                return Boolean.valueOf(a.isSome());
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F isNone_()
    {
        return new F() {

            public Boolean f(Option a)
            {
                return Boolean.valueOf(a.isNone());
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public final Object option(Object b, F f)
    {
        return isSome() ? f.f(some()) : b;
    }

    public final Object option(P1 b, F f)
    {
        return isSome() ? f.f(some()) : b._1();
    }

    public final int length()
    {
        return isSome() ? 1 : 0;
    }

    public final Object orSome(P1 a)
    {
        return isSome() ? some() : a._1();
    }

    public final Object orSome(Object a)
    {
        return isSome() ? some() : a;
    }

    public final Object valueE(P1 message)
    {
        if(isSome())
            return some();
        else
            throw Bottom.error((String)message._1());
    }

    public final Object valueE(String message)
    {
        if(isSome())
            return some();
        else
            throw Bottom.error(message);
    }

    public final Option map(F f)
    {
        return isSome() ? some(f.f(some())) : none();
    }

    public static F map()
    {
        return Function.curry(new F2() {

            public Option f(F abf, Option option)
            {
                return option.map(abf);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (Option)obj1);
            }

        }
);
    }

    public final Unit foreach(F f)
    {
        return isSome() ? (Unit)f.f(some()) : Unit.unit();
    }

    public final void foreachDoEffect(Effect1 f)
    {
        if(isSome())
            f.f(some());
    }

    public final Option filter(F f)
    {
        return isSome() ? ((Boolean)f.f(some())).booleanValue() ? this : none() : none();
    }

    public final Option bind(F f)
    {
        return isSome() ? (Option)f.f(some()) : none();
    }

    public final Option bind(Option ob, F f)
    {
        return ob.apply(map(f));
    }

    public final Option bind(Option ob, Option oc, F f)
    {
        return oc.apply(bind(ob, f));
    }

    public final Option bind(Option ob, Option oc, Option od, F f)
    {
        return od.apply(bind(ob, oc, f));
    }

    public final Option bind(Option ob, Option oc, Option od, Option oe, F f)
    {
        return oe.apply(bind(ob, oc, od, f));
    }

    public final Option bind(Option ob, Option oc, Option od, Option oe, Option of, F f)
    {
        return of.apply(bind(ob, oc, od, oe, f));
    }

    public final Option bind(Option ob, Option oc, Option od, Option oe, Option of, Option og, F f)
    {
        return og.apply(bind(ob, oc, od, oe, of, f));
    }

    public final Option bind(Option ob, Option oc, Option od, Option oe, Option of, Option og, Option oh, 
            F f)
    {
        return oh.apply(bind(ob, oc, od, oe, of, og, f));
    }

    public final Option bindProduct(Option ob)
    {
        return bind(ob, P.p2());
    }

    public final Option bindProduct(Option ob, Option oc)
    {
        return bind(ob, oc, P.p3());
    }

    public final Option bindProduct(Option ob, Option oc, Option od)
    {
        return bind(ob, oc, od, P.p4());
    }

    public final Option bindProduct(Option ob, Option oc, Option od, Option oe)
    {
        return bind(ob, oc, od, oe, P.p5());
    }

    public final Option bindProduct(Option ob, Option oc, Option od, Option oe, Option of)
    {
        return bind(ob, oc, od, oe, of, P.p6());
    }

    public final Option bindProduct(Option ob, Option oc, Option od, Option oe, Option of, Option og)
    {
        return bind(ob, oc, od, oe, of, og, P.p7());
    }

    public final Option bindProduct(Option ob, Option oc, Option od, Option oe, Option of, Option og, Option oh)
    {
        return bind(ob, oc, od, oe, of, og, oh, P.p8());
    }

    public final Option sequence(Option o)
    {
        F c = Function.constant(o);
        return bind(c);
    }

    public final Option apply(Option of)
    {
        return of.bind(new F() {

            public Option f(final F f)
            {
                return map(new F() {

                    public Object f(Object a)
                    {
                        return f.f(a);
                    }

                    final F val$f;
                    final _cls4 this$1;

                    
                    {
                        this.this$1 = _cls4.this;
                        f = f1;
                        super();
                    }
                }
);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final Option this$0;

            
            {
                this.this$0 = Option.this;
                super();
            }
        }
);
    }

    public final Option orElse(P1 o)
    {
        return isSome() ? this : (Option)o._1();
    }

    public final Option orElse(Option o)
    {
        return isSome() ? this : o;
    }

    public final Either toEither(P1 x)
    {
        return isSome() ? Either.right(some()) : Either.left(x._1());
    }

    public final Either toEither(Object x)
    {
        return isSome() ? Either.right(some()) : Either.left(x);
    }

    public final Validation toValidation(Object x)
    {
        return Validation.validation(toEither(x));
    }

    public static F toEither()
    {
        return Function.curry(new F2() {

            public Either f(Option a, Object x)
            {
                return a.toEither(x);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Option)obj, obj1);
            }

        }
);
    }

    public final List toList()
    {
        return isSome() ? List.cons(some(), List.nil()) : List.nil();
    }

    public final Stream toStream()
    {
        return isSome() ? Stream.nil().cons(some()) : Stream.nil();
    }

    public final fj.data.Array toArray()
    {
        return isSome() ? Array.array(new Object[] {
            some()
        }) : Array.empty();
    }

    public final fj.data.Array toArray(Class c)
    {
        if(isSome())
        {
            Object a[] = (Object[])(Object[])Array.newInstance(c.getComponentType(), 1);
            a[0] = some();
            return Array.array(a);
        } else
        {
            return Array.array((Object[])(Object[])Array.newInstance(c.getComponentType(), 0));
        }
    }

    public final Object[] array(Class c)
    {
        return toArray(c).array(c);
    }

    public final Object toNull()
    {
        return orSome(null);
    }

    public final boolean forall(F f)
    {
        return isNone() || ((Boolean)f.f(some())).booleanValue();
    }

    public final boolean exists(F f)
    {
        return isSome() && ((Boolean)f.f(some())).booleanValue();
    }

    public final Collection toCollection()
    {
        return toList().toCollection();
    }

    public static F some_()
    {
        return new F() {

            public Option f(Object t)
            {
                return Option.some(t);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
;
    }

    public static Option some(Object t)
    {
        return new Some(t);
    }

    public static F none_()
    {
        return new F() {

            public Option f(Object t)
            {
                return Option.none();
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
;
    }

    public static Option none()
    {
        return new None();
    }

    public static Option fromNull(Object t)
    {
        return t != null ? some(t) : none();
    }

    public static F fromNull()
    {
        return new F() {

            public Option f(Object t)
            {
                return Option.fromNull(t);
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

        }
;
    }

    public static Option join(Option o)
    {
        F id = Function.identity();
        return o.bind(id);
    }

    public static Option sequence(List a)
    {
        return a.isEmpty() ? some(List.nil()) : ((Option)a.head()).bind(new F(a) {

            public Option f(Object aa)
            {
                return Option.sequence(a.tail()).map(List.cons_(aa));
            }

            public volatile Object f(Object obj)
            {
                return f(obj);
            }

            final List val$a;

            
            {
                a = list;
                super();
            }
        }
);
    }

    public static Option iif(F f, Object a)
    {
        return ((Boolean)f.f(a)).booleanValue() ? some(a) : none();
    }

    public static Option iif(boolean p, P1 a)
    {
        return p ? some(a._1()) : none();
    }

    public static Option iif(boolean p, Object a)
    {
        return iif(p, P.p(a));
    }

    public static F2 iif()
    {
        return new F2() {

            public Option f(F p, Object a)
            {
                return Option.iif(p, a);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, obj1);
            }

        }
;
    }

    public static List somes(List as)
    {
        return as.filter(isSome_()).map(new F() {

            public Object f(Option o)
            {
                return o.some();
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
);
    }

    public static Stream somes(Stream as)
    {
        return as.filter(isSome_()).map(new F() {

            public Object f(Option o)
            {
                return o.some();
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
);
    }

    public static Option fromString(String s)
    {
        return fromNull(s).bind(new F() {

            public Option f(String s)
            {
                Option none = Option.none();
                return s.length() != 0 ? Option.some(s) : none;
            }

            public volatile Object f(Object obj)
            {
                return f((String)obj);
            }

        }
);
    }

    public static F fromString()
    {
        return new F() {

            public Option f(String s)
            {
                return Option.fromString(s);
            }

            public volatile Object f(Object obj)
            {
                return f((String)obj);
            }

        }
;
    }

    public static F fromSome()
    {
        return new F() {

            public Object f(Option option)
            {
                return option.some();
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }

    public static F liftM2(F f)
    {
        return Function.curry(new F2(f) {

            public Option f(Option a, Option b)
            {
                return a.bind(b, f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((Option)obj, (Option)obj1);
            }

            final F val$f;

            
            {
                f = f1;
                super();
            }
        }
);
    }

    public static F bind()
    {
        return Function.curry(new F2() {

            public Option f(F f, Option a)
            {
                return a.bind(f);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (Option)obj1);
            }

        }
);
    }

    public static F join()
    {
        return new F() {

            public Option f(Option option)
            {
                return Option.join(option);
            }

            public volatile Object f(Object obj)
            {
                return f((Option)obj);
            }

        }
;
    }


    public static final F parseByte = new F() {

        public Option f(String s)
        {
            return Validation.parseByte(s).toOption();
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F parseDouble = new F() {

        public Option f(String s)
        {
            return Validation.parseDouble(s).toOption();
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F parseFloat = new F() {

        public Option f(String s)
        {
            return Validation.parseFloat(s).toOption();
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F parseInt = new F() {

        public Option f(String s)
        {
            return Validation.parseInt(s).toOption();
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F parseLong = new F() {

        public Option f(String s)
        {
            return Validation.parseLong(s).toOption();
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;
    public static final F parseShort = new F() {

        public Option f(String s)
        {
            return Validation.parseShort(s).toOption();
        }

        public volatile Object f(Object obj)
        {
            return f((String)obj);
        }

    }
;

}
