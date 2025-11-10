// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Tasks.scala

package scala.collection.parallel;

import scala.Function0;
import scala.collection.Seq;
import scala.collection.mutable.ArrayBuffer;

// Referenced classes of package scala.collection.parallel:
//            Task

public interface Tasks
{
    public interface WrappedTask
    {

        public abstract Task body();

        public abstract Seq split();

        public abstract void compute();

        public abstract void start();

        public abstract void sync();

        public abstract boolean tryCancel();

        public abstract void release();

        public abstract Tasks scala$collection$parallel$Tasks$WrappedTask$$$outer();
    }

    public abstract class WrappedTask.class
    {

        public static void release(WrappedTask wrappedtask)
        {
        }

        public static void $init$(WrappedTask wrappedtask)
        {
        }
    }


    public abstract void scala$collection$parallel$Tasks$_setter_$debugMessages_$eq(ArrayBuffer arraybuffer);

    public abstract ArrayBuffer debugMessages();

    public abstract ArrayBuffer debuglog(String s);

    public abstract Object environment();

    public abstract Function0 execute(Task task);

    public abstract Object executeAndWaitResult(Task task);

    public abstract int parallelismLevel();
}
