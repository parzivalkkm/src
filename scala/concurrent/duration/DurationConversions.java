// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DurationConversions.scala

package scala.concurrent.duration;

import java.util.concurrent.TimeUnit;

// Referenced classes of package scala.concurrent.duration:
//            FiniteDuration, Deadline$, Deadline

public interface DurationConversions
{
    public static interface Classifier
    {

        public abstract Object convert(FiniteDuration finiteduration);
    }

    public static class spanConvert.
        implements Classifier
    {

        public FiniteDuration convert(FiniteDuration d)
        {
            return d;
        }

        public volatile Object convert(FiniteDuration d)
        {
            return convert(d);
        }

        public static final spanConvert. MODULE$ = this;

        static 
        {
            new spanConvert.();
        }

        public spanConvert.()
        {
        }
    }

    public static class fromNowConvert.
        implements Classifier
    {

        public Deadline convert(FiniteDuration d)
        {
            return Deadline$.MODULE$.now().$plus(d);
        }

        public volatile Object convert(FiniteDuration d)
        {
            return convert(d);
        }

        public static final fromNowConvert. MODULE$ = this;

        static 
        {
            new fromNowConvert.();
        }

        public fromNowConvert.()
        {
        }
    }


    public abstract FiniteDuration durationIn(TimeUnit timeunit);

    public abstract FiniteDuration nanoseconds();

    public abstract FiniteDuration nanos();

    public abstract FiniteDuration nanosecond();

    public abstract FiniteDuration nano();

    public abstract FiniteDuration microseconds();

    public abstract FiniteDuration micros();

    public abstract FiniteDuration microsecond();

    public abstract FiniteDuration micro();

    public abstract FiniteDuration milliseconds();

    public abstract FiniteDuration millis();

    public abstract FiniteDuration millisecond();

    public abstract FiniteDuration milli();

    public abstract FiniteDuration seconds();

    public abstract FiniteDuration second();

    public abstract FiniteDuration minutes();

    public abstract FiniteDuration minute();

    public abstract FiniteDuration hours();

    public abstract FiniteDuration hour();

    public abstract FiniteDuration days();

    public abstract FiniteDuration day();

    public abstract Object nanoseconds(Object obj, Classifier classifier);

    public abstract Object nanos(Object obj, Classifier classifier);

    public abstract Object nanosecond(Object obj, Classifier classifier);

    public abstract Object nano(Object obj, Classifier classifier);

    public abstract Object microseconds(Object obj, Classifier classifier);

    public abstract Object micros(Object obj, Classifier classifier);

    public abstract Object microsecond(Object obj, Classifier classifier);

    public abstract Object micro(Object obj, Classifier classifier);

    public abstract Object milliseconds(Object obj, Classifier classifier);

    public abstract Object millis(Object obj, Classifier classifier);

    public abstract Object millisecond(Object obj, Classifier classifier);

    public abstract Object milli(Object obj, Classifier classifier);

    public abstract Object seconds(Object obj, Classifier classifier);

    public abstract Object second(Object obj, Classifier classifier);

    public abstract Object minutes(Object obj, Classifier classifier);

    public abstract Object minute(Object obj, Classifier classifier);

    public abstract Object hours(Object obj, Classifier classifier);

    public abstract Object hour(Object obj, Classifier classifier);

    public abstract Object days(Object obj, Classifier classifier);

    public abstract Object day(Object obj, Classifier classifier);
}
