// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tuple2.scala

package scala;


// Referenced classes of package scala:
//            Serializable, Tuple2, None$, Some, 
//            Option

public final class Tuple2$
    implements Serializable
{

    public final String toString()
    {
        return "Tuple2";
    }

    public Tuple2 apply(Object _1, Object _2)
    {
        return new Tuple2(_1, _2);
    }

    public Option unapply(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2(x$0._1(), x$0._2())) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public Tuple2 apply$mZZc$sp(boolean _1, boolean _2)
    {
        return new Tuple2.mcZZ.sp(_1, _2);
    }

    public Tuple2 apply$mZCc$sp(boolean _1, char _2)
    {
        return new Tuple2.mcZC.sp(_1, _2);
    }

    public Tuple2 apply$mZDc$sp(boolean _1, double _2)
    {
        return new Tuple2.mcZD.sp(_1, _2);
    }

    public Tuple2 apply$mZIc$sp(boolean _1, int _2)
    {
        return new Tuple2.mcZI.sp(_1, _2);
    }

    public Tuple2 apply$mZJc$sp(boolean _1, long _2)
    {
        return new Tuple2.mcZJ.sp(_1, _2);
    }

    public Tuple2 apply$mCZc$sp(char _1, boolean _2)
    {
        return new Tuple2.mcCZ.sp(_1, _2);
    }

    public Tuple2 apply$mCCc$sp(char _1, char _2)
    {
        return new Tuple2.mcCC.sp(_1, _2);
    }

    public Tuple2 apply$mCDc$sp(char _1, double _2)
    {
        return new Tuple2.mcCD.sp(_1, _2);
    }

    public Tuple2 apply$mCIc$sp(char _1, int _2)
    {
        return new Tuple2.mcCI.sp(_1, _2);
    }

    public Tuple2 apply$mCJc$sp(char _1, long _2)
    {
        return new Tuple2.mcCJ.sp(_1, _2);
    }

    public Tuple2 apply$mDZc$sp(double _1, boolean _2)
    {
        return new Tuple2.mcDZ.sp(_1, _2);
    }

    public Tuple2 apply$mDCc$sp(double _1, char _2)
    {
        return new Tuple2.mcDC.sp(_1, _2);
    }

    public Tuple2 apply$mDDc$sp(double _1, double _2)
    {
        return new Tuple2.mcDD.sp(_1, _2);
    }

    public Tuple2 apply$mDIc$sp(double _1, int _2)
    {
        return new Tuple2.mcDI.sp(_1, _2);
    }

    public Tuple2 apply$mDJc$sp(double _1, long _2)
    {
        return new Tuple2.mcDJ.sp(_1, _2);
    }

    public Tuple2 apply$mIZc$sp(int _1, boolean _2)
    {
        return new Tuple2.mcIZ.sp(_1, _2);
    }

    public Tuple2 apply$mICc$sp(int _1, char _2)
    {
        return new Tuple2.mcIC.sp(_1, _2);
    }

    public Tuple2 apply$mIDc$sp(int _1, double _2)
    {
        return new Tuple2.mcID.sp(_1, _2);
    }

    public Tuple2 apply$mIIc$sp(int _1, int _2)
    {
        return new Tuple2.mcII.sp(_1, _2);
    }

    public Tuple2 apply$mIJc$sp(int _1, long _2)
    {
        return new Tuple2.mcIJ.sp(_1, _2);
    }

    public Tuple2 apply$mJZc$sp(long _1, boolean _2)
    {
        return new Tuple2.mcJZ.sp(_1, _2);
    }

    public Tuple2 apply$mJCc$sp(long _1, char _2)
    {
        return new Tuple2.mcJC.sp(_1, _2);
    }

    public Tuple2 apply$mJDc$sp(long _1, double _2)
    {
        return new Tuple2.mcJD.sp(_1, _2);
    }

    public Tuple2 apply$mJIc$sp(long _1, int _2)
    {
        return new Tuple2.mcJI.sp(_1, _2);
    }

    public Tuple2 apply$mJJc$sp(long _1, long _2)
    {
        return new Tuple2.mcJJ.sp(_1, _2);
    }

    public Option unapply$mZZc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcZZ.sp(x$0._1$mcZ$sp(), x$0._2$mcZ$sp())) : None$.MODULE$));
    }

    public Option unapply$mZCc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcZC.sp(x$0._1$mcZ$sp(), x$0._2$mcC$sp())) : None$.MODULE$));
    }

    public Option unapply$mZDc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcZD.sp(x$0._1$mcZ$sp(), x$0._2$mcD$sp())) : None$.MODULE$));
    }

    public Option unapply$mZIc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcZI.sp(x$0._1$mcZ$sp(), x$0._2$mcI$sp())) : None$.MODULE$));
    }

    public Option unapply$mZJc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcZJ.sp(x$0._1$mcZ$sp(), x$0._2$mcJ$sp())) : None$.MODULE$));
    }

    public Option unapply$mCZc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcCZ.sp(x$0._1$mcC$sp(), x$0._2$mcZ$sp())) : None$.MODULE$));
    }

    public Option unapply$mCCc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcCC.sp(x$0._1$mcC$sp(), x$0._2$mcC$sp())) : None$.MODULE$));
    }

    public Option unapply$mCDc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcCD.sp(x$0._1$mcC$sp(), x$0._2$mcD$sp())) : None$.MODULE$));
    }

    public Option unapply$mCIc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcCI.sp(x$0._1$mcC$sp(), x$0._2$mcI$sp())) : None$.MODULE$));
    }

    public Option unapply$mCJc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcCJ.sp(x$0._1$mcC$sp(), x$0._2$mcJ$sp())) : None$.MODULE$));
    }

    public Option unapply$mDZc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcDZ.sp(x$0._1$mcD$sp(), x$0._2$mcZ$sp())) : None$.MODULE$));
    }

    public Option unapply$mDCc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcDC.sp(x$0._1$mcD$sp(), x$0._2$mcC$sp())) : None$.MODULE$));
    }

    public Option unapply$mDDc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcDD.sp(x$0._1$mcD$sp(), x$0._2$mcD$sp())) : None$.MODULE$));
    }

    public Option unapply$mDIc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcDI.sp(x$0._1$mcD$sp(), x$0._2$mcI$sp())) : None$.MODULE$));
    }

    public Option unapply$mDJc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcDJ.sp(x$0._1$mcD$sp(), x$0._2$mcJ$sp())) : None$.MODULE$));
    }

    public Option unapply$mIZc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcIZ.sp(x$0._1$mcI$sp(), x$0._2$mcZ$sp())) : None$.MODULE$));
    }

    public Option unapply$mICc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcIC.sp(x$0._1$mcI$sp(), x$0._2$mcC$sp())) : None$.MODULE$));
    }

    public Option unapply$mIDc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcID.sp(x$0._1$mcI$sp(), x$0._2$mcD$sp())) : None$.MODULE$));
    }

    public Option unapply$mIIc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcII.sp(x$0._1$mcI$sp(), x$0._2$mcI$sp())) : None$.MODULE$));
    }

    public Option unapply$mIJc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcIJ.sp(x$0._1$mcI$sp(), x$0._2$mcJ$sp())) : None$.MODULE$));
    }

    public Option unapply$mJZc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcJZ.sp(x$0._1$mcJ$sp(), x$0._2$mcZ$sp())) : None$.MODULE$));
    }

    public Option unapply$mJCc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcJC.sp(x$0._1$mcJ$sp(), x$0._2$mcC$sp())) : None$.MODULE$));
    }

    public Option unapply$mJDc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcJD.sp(x$0._1$mcJ$sp(), x$0._2$mcD$sp())) : None$.MODULE$));
    }

    public Option unapply$mJIc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcJI.sp(x$0._1$mcJ$sp(), x$0._2$mcI$sp())) : None$.MODULE$));
    }

    public Option unapply$mJJc$sp(Tuple2 x$0)
    {
        return ((Option) (x$0 != null ? new Some(new Tuple2.mcJJ.sp(x$0._1$mcJ$sp(), x$0._2$mcJ$sp())) : None$.MODULE$));
    }

    private Tuple2$()
    {
    }

    public static final Tuple2$ MODULE$ = this;

    static 
    {
        new Tuple2$();
    }
}
