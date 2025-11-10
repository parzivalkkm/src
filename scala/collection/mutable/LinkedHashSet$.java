// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinkedHashSet.scala

package scala.collection.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.Serializable;
import scala.collection.*;
import scala.collection.generic.*;
import scala.runtime.*;

// Referenced classes of package scala.collection.mutable:
//            LinkedHashSet

public final class LinkedHashSet$ extends MutableSetFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return setCanBuildFrom();
    }

    public LinkedHashSet empty()
    {
        return new LinkedHashSet();
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile GenTraversable empty()
    {
        return empty();
    }

    private LinkedHashSet$()
    {
    }

    public static final LinkedHashSet$ MODULE$ = this;

    static 
    {
        new LinkedHashSet$();
    }

    // Unreferenced inner class scala/collection/mutable/LinkedHashSet$$anon$1

/* anonymous class */
    public class anon._cls1 extends AbstractIterator
    {

        private LinkedHashSet.Entry cur()
        {
            return cur;
        }

        private void cur_$eq(LinkedHashSet.Entry x$1)
        {
            cur = x$1;
        }

        public boolean hasNext()
        {
            return cur() != null;
        }

        public Object next()
        {
            if(!hasNext()) goto _L2; else goto _L1
_L1:
            Object res;
            res = cur().key();
            cur_$eq(cur().later());
            res;
              goto _L3
_L2:
            Iterator$.MODULE$.empty().next();
_L3:
            return;
        }

        private LinkedHashSet.Entry cur;

            public 
            {
                cur = $outer.firstEntry();
            }
    }


    // Unreferenced inner class scala/collection/mutable/LinkedHashSet$$anonfun$readObject$1

/* anonymous class */
    public class anonfun.readObject._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final LinkedHashSet.Entry apply()
        {
            return $outer.createNewEntry(in$1.readObject(), null);
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final LinkedHashSet $outer;
        private final ObjectInputStream in$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.in$1 = in$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/LinkedHashSet$$anonfun$writeObject$1

/* anonymous class */
    public class anonfun.writeObject._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(LinkedHashSet.Entry e)
        {
            out$1.writeObject(e.key());
        }

        public final volatile Object apply(Object v1)
        {
            apply((LinkedHashSet.Entry)v1);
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
