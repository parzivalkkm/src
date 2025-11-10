// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ObservableSet.scala

package scala.collection.mutable;

import scala.collection.script.*;

// Referenced classes of package scala.collection.mutable:
//            Set, Publisher, Undoable

public interface ObservableSet
    extends Set, Publisher
{

    public abstract ObservableSet scala$collection$mutable$ObservableSet$$super$$plus$eq(Object obj);

    public abstract ObservableSet scala$collection$mutable$ObservableSet$$super$$minus$eq(Object obj);

    public abstract void scala$collection$mutable$ObservableSet$$super$clear();

    public abstract ObservableSet $plus$eq(Object obj);

    public abstract ObservableSet $minus$eq(Object obj);

    public abstract void clear();

    // Unreferenced inner class scala/collection/mutable/ObservableSet$$anon$1

/* anonymous class */
    public class .anon._cls1 extends Include
        implements Undoable
    {

        public void undo()
        {
            $outer.$minus$eq(elem());
        }

        private final ObservableSet $outer;

            public 
            {
                if(ObservableSet.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ObservableSet.this;
                    super(elem$1);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/ObservableSet$$anon$2

/* anonymous class */
    public class .anon._cls2 extends Remove
        implements Undoable
    {

        public void undo()
        {
            $outer.$plus$eq(elem());
        }

        private final ObservableSet $outer;

            public 
            {
                if(ObservableSet.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = ObservableSet.this;
                    super(elem$2);
                    return;
                }
            }
    }


    // Unreferenced inner class scala/collection/mutable/ObservableSet$$anon$3

/* anonymous class */
    public class .anon._cls3 extends Reset
        implements Undoable
    {

        public void undo()
        {
            throw new UnsupportedOperationException("cannot undo");
        }

    }

}
