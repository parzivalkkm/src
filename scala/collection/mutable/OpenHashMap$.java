// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   OpenHashMap.scala

package scala.collection.mutable;

import scala.*;
import scala.collection.AbstractIterator;
import scala.collection.Seq;
import scala.collection.generic.BitOperations;
import scala.collection.generic.Growable;
import scala.runtime.*;
import scala.sys.package$;

// Referenced classes of package scala.collection.mutable:
//            OpenHashMap

public final class OpenHashMap$
{

    public OpenHashMap apply(Seq elems)
    {
        return (OpenHashMap)(new OpenHashMap()).$plus$plus$eq(elems);
    }

    public OpenHashMap empty()
    {
        return new OpenHashMap();
    }

    public int nextPowerOfTwo(int i)
    {
        return scala.collection.generic.BitOperations.Int..MODULE$.highestOneBit(i) << 1;
    }

    private OpenHashMap$()
    {
    }

    public static final OpenHashMap$ MODULE$ = this;

    static 
    {
        new OpenHashMap$();
    }

    // Unreferenced inner class scala/collection/mutable/OpenHashMap$$anon$1

/* anonymous class */
    public class anon._cls1 extends AbstractIterator
    {

        private int index()
        {
            return index;
        }

        private void index_$eq(int x$1)
        {
            index = x$1;
        }

        private int initialModCount()
        {
            return initialModCount;
        }

        private void advance()
        {
            if(initialModCount() != $outer.scala$collection$mutable$OpenHashMap$$modCount)
                throw package$.MODULE$.error("Concurrent modification");
_L7:
            if(index() > $outer.scala$collection$mutable$OpenHashMap$$mask()) goto _L2; else goto _L1
_L1:
            None$ none$;
            Option option;
            if($outer.scala$collection$mutable$OpenHashMap$$table()[index()] == null)
                continue; /* Loop/switch isn't completed */
            option = $outer.scala$collection$mutable$OpenHashMap$$table()[index()].value();
            option;
            option;
            none$ = None$.MODULE$;
            JVM INSTR ifnonnull 83;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_75;
_L4:
            break MISSING_BLOCK_LABEL_83;
            JVM INSTR pop ;
            if(none$ != null)
                break; /* Loop/switch isn't completed */
            continue; /* Loop/switch isn't completed */
            none$;
            equals();
            JVM INSTR ifeq 103;
               goto _L5 _L6
_L5:
            continue; /* Loop/switch isn't completed */
_L6:
            break; /* Loop/switch isn't completed */
              goto _L7
_L2:
        }

        public boolean hasNext()
        {
            advance();
            return index() <= $outer.scala$collection$mutable$OpenHashMap$$mask();
        }

        public Tuple2 next()
        {
            advance();
            OpenHashMap.OpenEntry result = $outer.scala$collection$mutable$OpenHashMap$$table()[index()];
            index_$eq(index() + 1);
            return new Tuple2(result.key(), result.value().get());
        }

        public volatile Object next()
        {
            return next();
        }

        private int index;
        private final int initialModCount;
        private final OpenHashMap $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    index = 0;
                    initialModCount = $outer.scala$collection$mutable$OpenHashMap$$modCount;
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/OpenHashMap$$anonfun$clone$1

/* anonymous class */
    public class anonfun.clone._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(OpenHashMap.OpenEntry entry)
        {
            it$1.scala$collection$mutable$OpenHashMap$$put(entry.key(), entry.hash(), entry.value().get());
        }

        public final volatile Object apply(Object v1)
        {
            apply((OpenHashMap.OpenEntry)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final OpenHashMap it$1;

            public 
            {
                this.it$1 = it$1;
                super();
            }
    }


    // Unreferenced inner class scala/collection/mutable/OpenHashMap$$anonfun$retain$1

/* anonymous class */
    public class anonfun.retain._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(OpenHashMap.OpenEntry entry)
        {
            if(!BoxesRunTime.unboxToBoolean(f$4.apply(entry.key(), entry.value().get())))
            {
                entry.value_$eq(None$.MODULE$);
                $outer.scala$collection$mutable$OpenHashMap$$size_$eq($outer.size() - 1);
                $outer.scala$collection$mutable$OpenHashMap$$deleted_$eq($outer.scala$collection$mutable$OpenHashMap$$deleted() + 1);
            }
        }

        public final volatile Object apply(Object v1)
        {
            apply((OpenHashMap.OpenEntry)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final OpenHashMap $outer;
        private final Function2 f$4;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.f$4 = f$4;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/OpenHashMap$$anonfun$foreach$1

/* anonymous class */
    public class anonfun.foreach._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(OpenHashMap.OpenEntry entry)
        {
            if($outer.scala$collection$mutable$OpenHashMap$$modCount != startModCount$1)
            {
                throw package$.MODULE$.error("Concurrent Modification");
            } else
            {
                f$2.apply(new Tuple2(entry.key(), entry.value().get()));
                return;
            }
        }

        public final volatile Object apply(Object v1)
        {
            apply((OpenHashMap.OpenEntry)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final OpenHashMap $outer;
        private final Function1 f$2;
        private final int startModCount$1;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    this.f$2 = f$2;
                    this.startModCount$1 = startModCount$1;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/OpenHashMap$$anonfun$growTable$1

/* anonymous class */
    public class anonfun.growTable._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(OpenHashMap.OpenEntry entry)
        {
            None$ none$;
            Option option;
            if(entry == null)
                break MISSING_BLOCK_LABEL_39;
            option = entry.value();
            option;
            option;
            none$ = None$.MODULE$;
            JVM INSTR ifnonnull 24;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_16;
_L2:
            break MISSING_BLOCK_LABEL_24;
            JVM INSTR pop ;
            if(none$ == null)
                break MISSING_BLOCK_LABEL_39;
            break MISSING_BLOCK_LABEL_31;
            none$;
            equals();
            JVM INSTR ifne 39;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_31;
_L4:
            break MISSING_BLOCK_LABEL_39;
            $outer.scala$collection$mutable$OpenHashMap$$addEntry(entry);
        }

        public final volatile Object apply(Object v1)
        {
            apply((OpenHashMap.OpenEntry)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final OpenHashMap $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/OpenHashMap$$anonfun$transform$1

/* anonymous class */
    public class anonfun.transform._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(OpenHashMap.OpenEntry entry)
        {
            entry.value_$eq(new Some(f$3.apply(entry.key(), entry.value().get())));
        }

        public final volatile Object apply(Object v1)
        {
            apply((OpenHashMap.OpenEntry)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Function2 f$3;

            public 
            {
                this.f$3 = f$3;
                super();
            }
    }


    // Unreferenced inner class scala/collection/mutable/OpenHashMap$$anonfun$foreachUndeletedEntry$1

/* anonymous class */
    public class anonfun.foreachUndeletedEntry._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(OpenHashMap.OpenEntry entry)
        {
            None$ none$;
            Option option;
            if(entry == null)
                break MISSING_BLOCK_LABEL_42;
            option = entry.value();
            option;
            option;
            none$ = None$.MODULE$;
            JVM INSTR ifnonnull 24;
               goto _L1 _L2
_L1:
            break MISSING_BLOCK_LABEL_16;
_L2:
            break MISSING_BLOCK_LABEL_24;
            JVM INSTR pop ;
            if(none$ == null)
                break MISSING_BLOCK_LABEL_42;
            break MISSING_BLOCK_LABEL_31;
            none$;
            equals();
            JVM INSTR ifne 42;
               goto _L3 _L4
_L3:
            break MISSING_BLOCK_LABEL_31;
_L4:
            break MISSING_BLOCK_LABEL_42;
            f$1.apply(entry);
        }

        public final volatile Object apply(Object v1)
        {
            apply((OpenHashMap.OpenEntry)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Function1 f$1;

            public 
            {
                this.f$1 = f$1;
                super();
            }
    }

}
