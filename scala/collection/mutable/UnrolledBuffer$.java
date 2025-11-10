// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   UnrolledBuffer.scala

package scala.collection.mutable;

import java.io.ObjectOutputStream;
import scala.Serializable;
import scala.collection.*;
import scala.collection.generic.CanBuildFrom;
import scala.collection.generic.ClassTagTraversableFactory;
import scala.reflect.ClassTag;
import scala.runtime.*;

// Referenced classes of package scala.collection.mutable:
//            UnrolledBuffer, Builder

public final class UnrolledBuffer$ extends ClassTagTraversableFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom(ClassTag t)
    {
        return new scala.collection.generic.ClassTagTraversableFactory.GenericCanBuildFrom(this, t);
    }

    public Builder newBuilder(ClassTag t)
    {
        return new UnrolledBuffer(t);
    }

    public int waterline()
    {
        return waterline;
    }

    public int waterlineDelim()
    {
        return waterlineDelim;
    }

    public int unrolledlength()
    {
        return unrolledlength;
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private UnrolledBuffer$()
    {
    }

    public static final UnrolledBuffer$ MODULE$ = this;
    private final int waterline = 50;
    private final int waterlineDelim = 100;
    private final int unrolledlength = 32;

    static 
    {
        new UnrolledBuffer$();
    }

    // Unreferenced inner class scala/collection/mutable/UnrolledBuffer$$anon$1

/* anonymous class */
    public class anon._cls1 extends AbstractIterator
    {

        private int pos()
        {
            return pos;
        }

        private void pos_$eq(int x$1)
        {
            pos = x$1;
        }

        private UnrolledBuffer.Unrolled node()
        {
            return node;
        }

        private void node_$eq(UnrolledBuffer.Unrolled x$1)
        {
            node = x$1;
        }

        private void scan()
        {
            pos_$eq(pos() + 1);
            while(pos() >= node().size()) 
            {
                pos_$eq(0);
                node_$eq(node().next());
                if(node() == null)
                    return;
            }
        }

        public boolean hasNext()
        {
            return node() != null;
        }

        public Object next()
        {
            if(!hasNext()) goto _L2; else goto _L1
_L1:
            Object r;
            r = ScalaRunTime$.MODULE$.array_apply(node().array(), pos());
            scan();
            r;
              goto _L3
_L2:
            Iterator$.MODULE$.empty().next();
_L3:
            return;
        }

        private int pos;
        private UnrolledBuffer.Unrolled node;

            public 
            {
                pos = -1;
                node = $outer.scala$collection$mutable$UnrolledBuffer$$headptr();
                scan();
            }
    }


    // Unreferenced inner class scala/collection/mutable/UnrolledBuffer$$anonfun$writeObject$1

/* anonymous class */
    public class anonfun.writeObject._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object elem)
        {
            out$1.writeObject(elem);
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final ObjectOutputStream out$1;

            public 
            {
                this.out$1 = out$1;
                super();
            }
    }

}
