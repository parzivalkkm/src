// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   XMLEventReader.scala

package scala.xml.pull;

import java.util.concurrent.LinkedBlockingQueue;
import scala.*;
import scala.collection.Iterator;
import scala.runtime.AbstractFunction0;
import scala.runtime.BoxedUnit;

public interface ProducerConsumerIterator
    extends Iterator
{

    public abstract void scala$xml$pull$ProducerConsumerIterator$_setter_$MaxQueueSize_$eq(int i);

    public abstract Object scala$xml$pull$ProducerConsumerIterator$$buffer();

    public abstract void scala$xml$pull$ProducerConsumerIterator$$buffer_$eq(Object obj);

    public abstract Object EndOfStream();

    public abstract int MaxQueueSize();

    public abstract Option interruptibly(Function0 function0);

    public abstract LinkedBlockingQueue scala$xml$pull$ProducerConsumerIterator$$queue();

    public abstract void produce(Object obj);

    public abstract boolean hasNext();

    public abstract Object next();

    public abstract boolean available();

    // Unreferenced inner class scala/xml/pull/ProducerConsumerIterator$$anonfun$produce$1

/* anonymous class */
    public class .anonfun.produce._cls1 extends scala.runtime.AbstractFunction0.mcV.sp
        implements Serializable
    {

        public final void apply()
        {
            $outer.scala$xml$pull$ProducerConsumerIterator$$queue().put(x$1);
        }

        public void apply$mcV$sp()
        {
            $outer.scala$xml$pull$ProducerConsumerIterator$$queue().put(x$1);
        }

        public final volatile Object apply()
        {
            apply();
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        public final ProducerConsumerIterator $outer;
        public final Object x$1;

            public 
            {
                if(ProducerConsumerIterator.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ProducerConsumerIterator.this;
                    this.x$1 = x$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/xml/pull/ProducerConsumerIterator$$anonfun$fillBuffer$1

/* anonymous class */
    public class .anonfun.fillBuffer._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final Object apply()
        {
            return $outer.scala$xml$pull$ProducerConsumerIterator$$queue().take();
        }

        public static final long serialVersionUID = 0L;
        private final ProducerConsumerIterator $outer;

            public 
            {
                if(ProducerConsumerIterator.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ProducerConsumerIterator.this;
                    super();
                    return;
                }
            }
    }

}
