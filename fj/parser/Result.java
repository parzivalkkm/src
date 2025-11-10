// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Result.java

package fj.parser;

import fj.*;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class Result
    implements Iterable
{

    private Result(Object i, Object a)
    {
        this.i = i;
        this.a = a;
    }

    public Object rest()
    {
        return i;
    }

    public Object value()
    {
        return a;
    }

    public Result mapRest(F f)
    {
        return result(f.f(i), a);
    }

    public F mapRest()
    {
        return new F() {

            public Result f(F f)
            {
                return mapRest(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final Result this$0;

            
            {
                this.this$0 = Result.this;
                super();
            }
        }
;
    }

    public Result mapValue(F f)
    {
        return result(i, f.f(a));
    }

    public F mapValue()
    {
        return new F() {

            public Result f(F f)
            {
                return mapValue(f);
            }

            public volatile Object f(Object obj)
            {
                return f((F)obj);
            }

            final Result this$0;

            
            {
                this.this$0 = Result.this;
                super();
            }
        }
;
    }

    public Result bimap(F f, F g)
    {
        return mapRest(f).mapValue(g);
    }

    public F bimap()
    {
        return Function.curry(new F2() {

            public Result f(F f, F g)
            {
                return bimap(f, g);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f((F)obj, (F)obj1);
            }

            final Result this$0;

            
            {
                this.this$0 = Result.this;
                super();
            }
        }
);
    }

    public Iterator iterator()
    {
        return new Iterator() {

            public boolean hasNext()
            {
                return !r;
            }

            public Object next()
            {
                if(r)
                {
                    throw new NoSuchElementException();
                } else
                {
                    r = true;
                    return a;
                }
            }

            public void remove()
            {
                throw new UnsupportedOperationException();
            }

            private boolean r;
            final Result this$0;

            
            {
                this.this$0 = Result.this;
                super();
            }
        }
;
    }

    public static Result result(Object i, Object a)
    {
        return new Result(i, a);
    }

    public static F result()
    {
        return Function.curry(new F2() {

            public Result f(Object i, Object a)
            {
                return Result.result(i, a);
            }

            public volatile Object f(Object obj, Object obj1)
            {
                return f(obj, obj1);
            }

        }
);
    }

    private final Object i;
    private final Object a;

}
