// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinkedHashMap.scala

package scala.collection.mutable;

import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import scala.Serializable;
import scala.Tuple2;
import scala.collection.*;
import scala.collection.generic.*;
import scala.runtime.*;

// Referenced classes of package scala.collection.mutable:
//            LinkedHashMap, LinkedEntry

public final class LinkedHashMap$ extends MutableMapFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return new scala.collection.generic.GenMapFactory.MapCanBuildFrom(this);
    }

    public LinkedHashMap empty()
    {
        return new LinkedHashMap();
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile GenMap empty()
    {
        return empty();
    }

    public volatile Map empty()
    {
        return empty();
    }

    private LinkedHashMap$()
    {
    }

    public static final LinkedHashMap$ MODULE$ = this;

    static 
    {
        new LinkedHashMap$();
    }

    // Unreferenced inner class scala/collection/mutable/LinkedHashMap$$anon$1

/* anonymous class */
    public class anon._cls1 extends AbstractIterator
    {

        private LinkedEntry cur()
        {
            return cur;
        }

        private void cur_$eq(LinkedEntry x$1)
        {
            cur = x$1;
        }

        public boolean hasNext()
        {
            return cur() != null;
        }

        public Tuple2 next()
        {
            if(!hasNext()) goto _L2; else goto _L1
_L1:
            Tuple2 res;
            res = new Tuple2(cur().key(), cur().value());
            cur_$eq(cur().later());
            res;
              goto _L3
_L2:
            (Tuple2)Iterator$.MODULE$.empty().next();
_L3:
            return;
        }

        public volatile Object next()
        {
            return next();
        }

        private LinkedEntry cur;

            public 
            {
                cur = $outer.firstEntry();
            }
    }


    // Unreferenced inner class scala/collection/mutable/LinkedHashMap$$anon$2

/* anonymous class */
    public class anon._cls2 extends AbstractIterator
    {

        private LinkedEntry cur()
        {
            return cur;
        }

        private void cur_$eq(LinkedEntry x$1)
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

        private LinkedEntry cur;

            public 
            {
                cur = $outer.firstEntry();
            }
    }


    // Unreferenced inner class scala/collection/mutable/LinkedHashMap$$anon$3

/* anonymous class */
    public class anon._cls3 extends AbstractIterator
    {

        private LinkedEntry cur()
        {
            return cur;
        }

        private void cur_$eq(LinkedEntry x$1)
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
            res = cur().value();
            cur_$eq(cur().later());
            res;
              goto _L3
_L2:
            Iterator$.MODULE$.empty().next();
_L3:
            return;
        }

        private LinkedEntry cur;

            public 
            {
                cur = $outer.firstEntry();
            }
    }


    // Unreferenced inner class scala/collection/mutable/LinkedHashMap$$anonfun$readObject$1

/* anonymous class */
    public class anonfun.readObject._cls1 extends AbstractFunction0
        implements Serializable
    {

        public final LinkedEntry apply()
        {
            return $outer.createNewEntry(in$1.readObject(), in$1.readObject());
        }

        public final volatile Object apply()
        {
            return apply();
        }

        public static final long serialVersionUID = 0L;
        private final LinkedHashMap $outer;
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


    // Unreferenced inner class scala/collection/mutable/LinkedHashMap$$anonfun$writeObject$1

/* anonymous class */
    public class anonfun.writeObject._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(LinkedEntry entry)
        {
            out$1.writeObject(entry.key());
            out$1.writeObject(entry.value());
        }

        public final volatile Object apply(Object v1)
        {
            apply((LinkedEntry)v1);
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
