// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ListBuffer.scala

package scala.collection.mutable;

import java.util.NoSuchElementException;
import scala.Serializable;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.immutable.List;

// Referenced classes of package scala.collection.mutable:
//            GrowingBuilder, ListBuffer, Builder

public final class ListBuffer$ extends SeqFactory
    implements Serializable
{

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Builder newBuilder()
    {
        return new GrowingBuilder(new ListBuffer());
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    private ListBuffer$()
    {
    }

    public static final ListBuffer$ MODULE$ = this;

    static 
    {
        new ListBuffer$();
    }

    // Unreferenced inner class scala/collection/mutable/ListBuffer$$anon$1

/* anonymous class */
    public class anon._cls1 extends AbstractIterator
    {

        private List cursor()
        {
            return cursor;
        }

        private void cursor_$eq(List x$1)
        {
            cursor = x$1;
        }

        private int delivered()
        {
            return delivered;
        }

        private void delivered_$eq(int x$1)
        {
            delivered = x$1;
        }

        public boolean hasNext()
        {
            return delivered() < $outer.length();
        }

        public Object next()
        {
            if(hasNext())
            {
                if(cursor() == null)
                    cursor_$eq($outer.scala$collection$mutable$ListBuffer$$start());
                else
                    cursor_$eq((List)cursor().tail());
                delivered_$eq(delivered() + 1);
                return cursor().head();
            } else
            {
                throw new NoSuchElementException("next on empty Iterator");
            }
        }

        private List cursor;
        private int delivered;
        private final ListBuffer $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    cursor = null;
                    delivered = 0;
                    return;
                }
            }
    }

}
