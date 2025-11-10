// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Vector.scala

package scala.collection.immutable;

import scala.Serializable;
import scala.collection.*;
import scala.collection.generic.*;
import scala.collection.mutable.Builder;

// Referenced classes of package scala.collection.immutable:
//            VectorBuilder, Vector

public final class Vector$ extends SeqFactory
    implements Serializable
{

    private scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF$lzycompute()
    {
        Vector$ vector$ = this;
        JVM INSTR monitorenter ;
        if(!bitmap$0)
        {
            ReusableCBF = IndexedSeq$.MODULE$.ReusableCBF();
            bitmap$0 = true;
        }
        this;
        JVM INSTR monitorexit ;
        return ReusableCBF;
        vector$;
        JVM INSTR monitorexit ;
        throw ;
    }

    private scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom VectorReusableCBF()
    {
        return VectorReusableCBF;
    }

    public scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF()
    {
        return bitmap$0 ? ReusableCBF : ReusableCBF$lzycompute();
    }

    public Builder newBuilder()
    {
        return new VectorBuilder();
    }

    public CanBuildFrom canBuildFrom()
    {
        return ReusableCBF();
    }

    public Vector NIL()
    {
        return NIL;
    }

    public Vector empty()
    {
        return NIL();
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile GenTraversable empty()
    {
        return empty();
    }

    private Vector$()
    {
    }

    public static final Vector$ MODULE$ = this;
    private final scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom VectorReusableCBF = new Vector.VectorReusableCBF();
    private scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom ReusableCBF;
    private final Vector NIL = new Vector(0, 0, 0);
    private volatile boolean bitmap$0;

    static 
    {
        new Vector$();
    }

    // Unreferenced inner class scala/collection/immutable/Vector$$anon$1

/* anonymous class */
    public class anon._cls1 extends AbstractIterator
    {

        private int i()
        {
            return i;
        }

        private void i_$eq(int x$1)
        {
            i = x$1;
        }

        public boolean hasNext()
        {
            return 0 < i();
        }

        public Object next()
        {
            if(0 >= i()) goto _L2; else goto _L1
_L1:
            i_$eq(i() - 1);
            $outer.apply(i());
              goto _L3
_L2:
            Iterator$.MODULE$.empty().next();
_L3:
            return;
        }

        private int i;
        private final Vector $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    i = $outer.length();
                    return;
                }
            }
    }

}
