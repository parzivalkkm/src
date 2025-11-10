// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObservableMap.scala

package scala.collection.mutable;

import scala.Some;
import scala.Tuple2;
import scala.collection.script.*;

// Referenced classes of package scala.collection.mutable:
//            Map, Publisher, Undoable

public interface ObservableMap
    extends Map, Publisher
{

    public abstract ObservableMap scala$collection$mutable$ObservableMap$$super$$plus$eq(Tuple2 tuple2);

    public abstract ObservableMap scala$collection$mutable$ObservableMap$$super$$minus$eq(Object obj);

    public abstract void scala$collection$mutable$ObservableMap$$super$clear();

    public abstract ObservableMap $plus$eq(Tuple2 tuple2);

    public abstract ObservableMap $minus$eq(Object obj);

    public abstract void clear();

    // Unreferenced inner class scala/collection/mutable/ObservableMap$$anon$1

/* anonymous class */
    public class .anon._cls1 extends Include
        implements Undoable
    {

        public void undo()
        {
            $outer.$minus$eq(key$1);
        }

        private final ObservableMap $outer;
        private final Object key$1;

            public 
            {
                if(ObservableMap.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ObservableMap.this;
                    this.key$1 = key$1;
                    super(new Tuple2(key$1, value$1));
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/ObservableMap$$anon$2

/* anonymous class */
    public class .anon._cls2 extends Update
        implements Undoable
    {

        public void undo()
        {
            $outer.$plus$eq(new Tuple2(key$1, x2$1.x()));
        }

        private final ObservableMap $outer;
        private final Object key$1;
        private final Some x2$1;

            public 
            {
                if(ObservableMap.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ObservableMap.this;
                    this.key$1 = key$1;
                    this.x2$1 = x2$1;
                    super(new Tuple2(key$1, value$1));
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/ObservableMap$$anon$3

/* anonymous class */
    public class .anon._cls3 extends Remove
        implements Undoable
    {

        public void undo()
        {
            $outer.update(key$2, x2$2.x());
        }

        private final ObservableMap $outer;
        private final Some x2$2;
        private final Object key$2;

            public 
            {
                if(ObservableMap.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ObservableMap.this;
                    this.x2$2 = x2$2;
                    this.key$2 = key$2;
                    super(new Tuple2(key$2, x2$2.x()));
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/ObservableMap$$anon$4

/* anonymous class */
    public class .anon._cls4 extends Reset
        implements Undoable
    {

        public void undo()
        {
            throw new UnsupportedOperationException("cannot undo");
        }

    }

}
