// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Option.scala

package scala;

import scala.collection.Iterable;
import scala.collection.Iterator;
import scala.collection.Iterator$;
import scala.collection.immutable.List;
import scala.collection.immutable.Nil$;
import scala.runtime.AbstractFunction0;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxesRunTime;
import scala.util.Either;
import scala.util.Left$;
import scala.util.Right$;

// Referenced classes of package scala:
//            Product, Serializable, Option$, Function0, 
//            None$, Some, Function1, PartialFunction, 
//            package$, Predef

public abstract class Option
    implements Product, Serializable
{
    public class WithFilter
    {

        public Option map(Function1 f)
        {
            Function1 function1;
            Option option;
            Option option1 = scala$Option$WithFilter$$$outer();
            function1 = scala$Option$WithFilter$$p;
            option = option1;
            Object obj;
            Object obj1 = !option1.isEmpty() && !BoxesRunTime.unboxToBoolean(function1.apply(option.get())) ? ((Object) (None$.MODULE$)) : ((Object) (option));
            obj = obj1;
            return ((Option) (((Option) (obj1)).isEmpty() ? None$.MODULE$ : new Some(f.apply(((Option) (obj)).get()))));
        }

        public Option flatMap(Function1 f)
        {
            Function1 function1;
            Option option;
            Option option1 = scala$Option$WithFilter$$$outer();
            function1 = scala$Option$WithFilter$$p;
            option = option1;
            Object obj;
            Object obj1 = !option1.isEmpty() && !BoxesRunTime.unboxToBoolean(function1.apply(option.get())) ? ((Object) (None$.MODULE$)) : ((Object) (option));
            obj = obj1;
            return ((Option) (((Option) (obj1)).isEmpty() ? None$.MODULE$ : (Option)f.apply(((Option) (obj)).get())));
        }

        public void foreach(Function1 f)
        {
            Function1 function1;
            Option option;
            Option option1 = scala$Option$WithFilter$$$outer();
            function1 = scala$Option$WithFilter$$p;
            option = option1;
            Object obj;
            Object obj1 = !option1.isEmpty() && !BoxesRunTime.unboxToBoolean(function1.apply(option.get())) ? ((Object) (None$.MODULE$)) : ((Object) (option));
            obj = obj1;
            if(!((Option) (obj1)).isEmpty())
                f.apply(((Option) (obj)).get());
        }

        public WithFilter withFilter(Function1 q)
        {
            return scala$Option$WithFilter$$$outer(). new WithFilter(new Serializable(q) {

                public final boolean apply(Object x)
                {
                    return BoxesRunTime.unboxToBoolean($outer.p.apply(x)) && BoxesRunTime.unboxToBoolean(q$1.apply(x));
                }

                public final volatile Object apply(Object v1)
                {
                    return BoxesRunTime.boxToBoolean(apply(v1));
                }

                public static final long serialVersionUID = 0L;
                private final WithFilter $outer;
                private final Function1 q$1;

                public 
                {
                    if(WithFilter.this == null)
                    {
                        throw new NullPointerException();
                    } else
                    {
                        this.$outer = WithFilter.this;
                        this.q$1 = q$1;
                        super();
                        return;
                    }
                }
            }
);
        }

        public Option scala$Option$WithFilter$$$outer()
        {
            return $outer;
        }

        public final Function1 scala$Option$WithFilter$$p;
        public final Option $outer;

        public WithFilter(Function1 p)
        {
            scala$Option$WithFilter$$p = p;
            if(Option.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Option.this;
                super();
                return;
            }
        }
    }


    public static Option empty()
    {
        return Option$.MODULE$.empty();
    }

    public static Option apply(Object obj)
    {
        return Option$.MODULE$.apply(obj);
    }

    public static Iterable option2Iterable(Option option)
    {
        return Option$.MODULE$.option2Iterable(option);
    }

    public Iterator productIterator()
    {
        return Product.class.productIterator(this);
    }

    public String productPrefix()
    {
        return Product.class.productPrefix(this);
    }

    public abstract boolean isEmpty();

    public boolean isDefined()
    {
        return !isEmpty();
    }

    public abstract Object get();

    public final Object getOrElse(Function0 default)
    {
        return isEmpty() ? default.apply() : get();
    }

    public final Object orNull(Predef..less.colon.less ev)
    {
        return getOrElse(new Serializable(ev) {

            public final Object apply()
            {
                return ev$1.apply(null);
            }

            public static final long serialVersionUID = 0L;
            public final Predef..less.colon.less ev$1;

            public 
            {
                this.ev$1 = ev$1;
                super();
            }
        }
);
    }

    public final Option map(Function1 f)
    {
        return ((Option) (isEmpty() ? None$.MODULE$ : new Some(f.apply(get()))));
    }

    public final Object fold(Function0 ifEmpty, Function1 f)
    {
        return isEmpty() ? ifEmpty.apply() : f.apply(get());
    }

    public final Option flatMap(Function1 f)
    {
        return ((Option) (isEmpty() ? None$.MODULE$ : (Option)f.apply(get())));
    }

    public Option flatten(Predef..less.colon.less ev)
    {
        return ((Option) (isEmpty() ? None$.MODULE$ : (Option)ev.apply(get())));
    }

    public final Option filter(Function1 p)
    {
        return ((Option) (!isEmpty() && !BoxesRunTime.unboxToBoolean(p.apply(get())) ? None$.MODULE$ : this));
    }

    public final Option filterNot(Function1 p)
    {
        return ((Option) (isEmpty() || !BoxesRunTime.unboxToBoolean(p.apply(get())) ? this : None$.MODULE$));
    }

    public final boolean nonEmpty()
    {
        return isDefined();
    }

    public final WithFilter withFilter(Function1 p)
    {
        return new WithFilter(p);
    }

    public final boolean exists(Function1 p)
    {
        return !isEmpty() && BoxesRunTime.unboxToBoolean(p.apply(get()));
    }

    public final boolean forall(Function1 p)
    {
        return isEmpty() || BoxesRunTime.unboxToBoolean(p.apply(get()));
    }

    public final void foreach(Function1 f)
    {
        if(!isEmpty())
            f.apply(get());
    }

    public final Option collect(PartialFunction pf)
    {
        return ((Option) (isEmpty() || !pf.isDefinedAt(get()) ? None$.MODULE$ : new Some(pf.apply(get()))));
    }

    public final Option orElse(Function0 alternative)
    {
        return isEmpty() ? (Option)alternative.apply() : this;
    }

    public Iterator iterator()
    {
        return isEmpty() ? Iterator$.MODULE$.empty() : Iterator$.MODULE$.single(get());
    }

    public List toList()
    {
        return ((List) (isEmpty() ? Nil$.MODULE$ : new scala.collection.immutable..colon.colon(get(), Nil$.MODULE$)));
    }

    public final Either toRight(Function0 left)
    {
        return ((Either) (isEmpty() ? package$.MODULE$.Left().apply(left.apply()) : package$.MODULE$.Right().apply(get())));
    }

    public final Either toLeft(Function0 right)
    {
        return ((Either) (isEmpty() ? package$.MODULE$.Right().apply(right.apply()) : package$.MODULE$.Left().apply(get())));
    }

    public Option()
    {
        Product.class.$init$(this);
    }
}
