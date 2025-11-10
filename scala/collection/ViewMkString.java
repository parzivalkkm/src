// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   TraversableViewLike.scala

package scala.collection;

import scala.Serializable;
import scala.collection.mutable.StringBuilder;
import scala.runtime.*;

// Referenced classes of package scala.collection:
//            Seq

public interface ViewMkString
{

    public abstract Seq thisSeq();

    public abstract String mkString();

    public abstract String mkString(String s);

    public abstract String mkString(String s, String s1, String s2);

    public abstract StringBuilder addString(StringBuilder stringbuilder, String s, String s1, String s2);

    // Unreferenced inner class scala/collection/ViewMkString$$anonfun$addString$1

/* anonymous class */
    public class .anonfun.addString._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final StringBuilder apply(Object x)
        {
            if(!first$1.elem) goto _L2; else goto _L1
_L1:
            first$1.elem = false;
            BoxedUnit.UNIT;
              goto _L3
_L2:
            b$1.append(sep$1);
_L3:
            JVM INSTR pop ;
            return b$1.append(x);
        }

        public final volatile Object apply(Object v1)
        {
            return apply(v1);
        }

        public static final long serialVersionUID = 0L;
        private final BooleanRef first$1;
        private final StringBuilder b$1;
        private final String sep$1;

            public 
            {
                this.first$1 = first$1;
                this.b$1 = b$1;
                this.sep$1 = sep$1;
                super();
            }
    }

}
