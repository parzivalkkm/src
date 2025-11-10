// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   App.scala

package scala;

import scala.collection.mutable.ListBuffer;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;

// Referenced classes of package scala:
//            DelayedInit, Function0, Serializable

public interface App
    extends DelayedInit
{

    public abstract void scala$App$_setter_$executionStart_$eq(long l);

    public abstract void scala$App$_setter_$scala$App$$initCode_$eq(ListBuffer listbuffer);

    public abstract long executionStart();

    public abstract String[] args();

    public abstract String[] scala$App$$_args();

    public abstract void scala$App$$_args_$eq(String as[]);

    public abstract ListBuffer scala$App$$initCode();

    public abstract void delayedInit(Function0 function0);

    public abstract void main(String args1[]);

    // Unreferenced inner class scala/App$$anonfun$main$1

/* anonymous class */
    public class .anonfun.main._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Function0 proc)
        {
            proc.apply$mcV$sp();
        }

        public final volatile Object apply(Object v1)
        {
            apply((Function0)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;

    }

}
