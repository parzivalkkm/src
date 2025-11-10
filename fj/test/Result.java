// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Result.java

package fj.test;

import fj.F;
import fj.P1;
import fj.data.List;
import fj.data.Option;

// Referenced classes of package fj.test:
//            Arg

public final class Result
{
    private static final class R extends Enum
    {

        public static R[] values()
        {
            return (R[])$VALUES.clone();
        }

        public static R valueOf(String name)
        {
            return (R)Enum.valueOf(fj/test/Result$R, name);
        }

        public static final R Unfalsified;
        public static final R Falsified;
        public static final R Proven;
        public static final R Exception;
        public static final R NoResult;
        private static final R $VALUES[];

        static 
        {
            Unfalsified = new R("Unfalsified", 0);
            Falsified = new R("Falsified", 1);
            Proven = new R("Proven", 2);
            Exception = new R("Exception", 3);
            NoResult = new R("NoResult", 4);
            $VALUES = (new R[] {
                Unfalsified, Falsified, Proven, Exception, NoResult
            });
        }

        private R(String s, int i)
        {
            super(s, i);
        }
    }


    private Result(Option args, R r, Option t)
    {
        this.args = args;
        this.r = r;
        this.t = t;
    }

    public Option args()
    {
        return args;
    }

    public Option exception()
    {
        return t;
    }

    public boolean isUnfalsified()
    {
        return r == R.Unfalsified;
    }

    public boolean isFalsified()
    {
        return r == R.Falsified;
    }

    public boolean isProven()
    {
        return r == R.Proven;
    }

    public boolean isException()
    {
        return r == R.Exception;
    }

    public boolean isNoResult()
    {
        return r == R.NoResult;
    }

    public boolean failed()
    {
        return isFalsified() || isException();
    }

    public boolean passed()
    {
        return isUnfalsified() || isProven();
    }

    public Result provenAsUnfalsified()
    {
        return isProven() ? unfalsified((List)args.some()) : this;
    }

    public Result addArg(Arg a)
    {
        F cons = List.cons();
        return new Result(args.map((F)cons.f(a)), r, t);
    }

    public Option toOption()
    {
        if(isNoResult())
            return Option.none();
        else
            return Option.some(this);
    }

    public static Result noResult(Option r)
    {
        return (Result)r.orSome(new P1() {

            public Result _1()
            {
                return Result.noResult();
            }

            public volatile Object _1()
            {
                return _1();
            }

        }
);
    }

    public static Result noResult()
    {
        return new Result(Option.none(), R.NoResult, Option.none());
    }

    public static Result unfalsified(List args)
    {
        return new Result(Option.some(args), R.Unfalsified, Option.none());
    }

    public static Result falsified(List args)
    {
        return new Result(Option.some(args), R.Falsified, Option.none());
    }

    public static Result proven(List args)
    {
        return new Result(Option.some(args), R.Proven, Option.none());
    }

    public static Result exception(List args, Throwable t)
    {
        return new Result(Option.some(args), R.Exception, Option.some(t));
    }

    private final Option args;
    private final R r;
    private final Option t;
}
