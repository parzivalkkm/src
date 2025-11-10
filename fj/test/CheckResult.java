// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CheckResult.java

package fj.test;

import fj.*;
import fj.data.List;
import fj.data.Option;
import java.io.PrintWriter;
import java.io.StringWriter;

// Referenced classes of package fj.test:
//            Arg

public final class CheckResult
{
    private static final class R extends Enum
    {

        public static R[] values()
        {
            return (R[])$VALUES.clone();
        }

        public static R valueOf(String name)
        {
            return (R)Enum.valueOf(fj/test/CheckResult$R, name);
        }

        public static final R Passed;
        public static final R Proven;
        public static final R Falsified;
        public static final R Exhausted;
        public static final R PropException;
        public static final R GenException;
        private static final R $VALUES[];

        static 
        {
            Passed = new R("Passed", 0);
            Proven = new R("Proven", 1);
            Falsified = new R("Falsified", 2);
            Exhausted = new R("Exhausted", 3);
            PropException = new R("PropException", 4);
            GenException = new R("GenException", 5);
            $VALUES = (new R[] {
                Passed, Proven, Falsified, Exhausted, PropException, GenException
            });
        }

        private R(String s, int i)
        {
            super(s, i);
        }
    }


    private CheckResult(R r, Option args, Option ex, int succeeded, int discarded)
    {
        this.r = r;
        this.args = args;
        this.ex = ex;
        this.succeeded = succeeded;
        this.discarded = discarded;
    }

    public static CheckResult passed(int succeeded, int discarded)
    {
        return new CheckResult(R.Passed, Option.none(), Option.none(), succeeded, discarded);
    }

    public static CheckResult proven(List args, int succeeded, int discarded)
    {
        return new CheckResult(R.Proven, Option.some(args), Option.none(), succeeded, discarded);
    }

    public static CheckResult falsified(List args, int succeeded, int discarded)
    {
        return new CheckResult(R.Falsified, Option.some(args), Option.none(), succeeded, discarded);
    }

    public static CheckResult exhausted(int succeeded, int discarded)
    {
        return new CheckResult(R.Exhausted, Option.none(), Option.none(), succeeded, discarded);
    }

    public static CheckResult propException(List args, Throwable ex, int succeeded, int discarded)
    {
        return new CheckResult(R.PropException, Option.some(args), Option.some(ex), succeeded, discarded);
    }

    public static CheckResult genException(Throwable ex, int succeeded, int discarded)
    {
        return new CheckResult(R.GenException, Option.none(), Option.some(ex), succeeded, discarded);
    }

    public boolean isPassed()
    {
        return r == R.Passed;
    }

    public boolean isProven()
    {
        return r == R.Proven;
    }

    public boolean isFalsified()
    {
        return r == R.Falsified;
    }

    public boolean isExhausted()
    {
        return r == R.Exhausted;
    }

    public boolean isPropException()
    {
        return r == R.PropException;
    }

    public boolean isGenException()
    {
        return r == R.GenException;
    }

    public Option args()
    {
        return args;
    }

    public Option exception()
    {
        return ex;
    }

    public int succeeded()
    {
        return succeeded;
    }

    public int discarded()
    {
        return discarded;
    }

    public static Show summary(Show sa)
    {
        return Show.showS(new F(sa) {

            private String test(CheckResult r)
            {
                return r.succeeded() != 1 ? "tests" : "test";
            }

            private String arguments(CheckResult r)
            {
                List args = (List)r.args().some();
                return args.length() != 1 ? (new StringBuilder()).append("arguments: ").append(Show.listShow(sa).showS(args)).toString() : (new StringBuilder()).append("argument: ").append(sa.showS(args.head())).toString();
            }

            public String f(CheckResult r)
            {
                if(r.isProven())
                    return (new StringBuilder()).append("OK, property proven with ").append(arguments(r)).toString();
                if(r.isPassed())
                    return (new StringBuilder()).append("OK, passed ").append(r.succeeded()).append(' ').append(test(r)).append(r.discarded() <= 0 ? "" : (new StringBuilder()).append(" (").append(r.discarded()).append(" discarded)").toString()).append('.').toString();
                if(r.isFalsified())
                    return (new StringBuilder()).append("Falsified after ").append(r.succeeded()).append(" passed ").append(test(r)).append(" with ").append(arguments(r)).toString();
                if(r.isExhausted())
                    return (new StringBuilder()).append("Gave up after ").append(r.succeeded()).append(" passed ").append(test(r)).append(" and ").append(r.discarded()).append(" discarded tests.").toString();
                if(r.isPropException())
                {
                    StringWriter sw = new StringWriter();
                    PrintWriter pw = new PrintWriter(sw);
                    ((Throwable)r.exception().some()).printStackTrace(pw);
                    return (new StringBuilder()).append("Exception on property evaluation with ").append(arguments(r)).append(System.getProperty("line.separator")).append(sw).toString();
                }
                if(r.isGenException())
                {
                    StringWriter sw = new StringWriter();
                    PrintWriter pw = new PrintWriter(sw);
                    ((Throwable)r.exception().some()).printStackTrace(pw);
                    return (new StringBuilder()).append("Exception on argument generation ").append(System.getProperty("line.separator")).append(sw).toString();
                } else
                {
                    throw Bottom.decons(r.getClass());
                }
            }

            public volatile Object f(Object obj)
            {
                return f((CheckResult)obj);
            }

            final Show val$sa;

            
            {
                sa = show;
                super();
            }
        }
);
    }

    public static Show summaryEx(Show sa)
    {
        return Show.showS(new F(sa) {

            public String f(CheckResult r)
            {
                String s = CheckResult.summary(sa).show(r).toString();
                if(r.isProven() || r.isPassed() || r.isExhausted())
                    return s;
                if(r.isFalsified() || r.isPropException() || r.isGenException())
                    throw new Error(s);
                else
                    throw Bottom.decons(r.getClass());
            }

            public volatile Object f(Object obj)
            {
                return f((CheckResult)obj);
            }

            final Show val$sa;

            
            {
                sa = show;
                super();
            }
        }
);
    }

    private final R r;
    private final Option args;
    private final Option ex;
    private final int succeeded;
    private final int discarded;
    public static final Show summary;
    public static final Show summaryEx;

    static 
    {
        summary = summary(Arg.argShow);
        summaryEx = summaryEx(Arg.argShow);
    }
}
