// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Inclusion.scala

package scala.util.automata;

import scala.Serializable;
import scala.collection.Seq;
import scala.runtime.*;

// Referenced classes of package scala.util.automata:
//            DetWordAutom

/**
 * @deprecated Interface Inclusion is deprecated
 */

public interface Inclusion
{

    public abstract Seq labels();

    public abstract boolean inclusion(DetWordAutom detwordautom, DetWordAutom detwordautom1);

    // Unreferenced inner class scala/util/automata/Inclusion$$anonfun$inclusion$1

/* anonymous class */
    public class .anonfun.inclusion._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object letter)
        {
            int r1 = dfa1$1.next(q1$1.elem, letter);
            int r2 = dfa2$1.next(q2$1.elem, letter);
            if(dfa1$1.isFinal(r1) && !dfa2$1.isFinal(r2))
                result$1.elem = false;
            int test = class.encode._mth1($outer, r1, r2, dfa1$1);
            if(mark$1[test] == 0)
            {
                mark$1[last$1.elem] = test;
                mark$1[test] = max$1;
                last$1.elem = test;
            }
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Inclusion $outer;
        private final IntRef q1$1;
        private final IntRef q2$1;
        private final int max$1;
        private final int mark$1[];
        private final BooleanRef result$1;
        private final IntRef last$1;
        private final DetWordAutom dfa1$1;
        private final DetWordAutom dfa2$1;

            public 
            {
                if(Inclusion.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Inclusion.this;
                    this.q1$1 = q1$1;
                    this.q2$1 = q2$1;
                    this.max$1 = max$1;
                    this.mark$1 = mark$1;
                    this.result$1 = result$1;
                    this.last$1 = last$1;
                    this.dfa1$1 = dfa1$1;
                    this.dfa2$1 = dfa2$1;
                    super();
                    return;
                }
            }

        private class class
        {

            public static boolean inclusion(Inclusion $this, DetWordAutom dfa1, DetWordAutom dfa2)
            {
                IntRef q1 = new IntRef(0);
                IntRef q2 = new IntRef(0);
                int max = 1 + dfa1.nstates() * dfa2.nstates();
                int mark[] = new int[max];
                BooleanRef result = new BooleanRef(true);
                int current = encode$1($this, q1.elem, q2.elem, dfa1);
                IntRef last = new IntRef(current);
                mark[last.elem] = max;
                while(current != 0 && result.elem) 
                {
                    $this.labels().foreach($this. new Serializable(q1, q2, max, mark, result, last, dfa1, dfa2)     public class .anonfun.inclusion._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(Object letter)
        {
            int r1 = dfa1$1.next(q1$1.elem, letter);
            int r2 = dfa2$1.next(q2$1.elem, letter);
            if(dfa1$1.isFinal(r1) && !dfa2$1.isFinal(r2))
                result$1.elem = false;
            int test = class.encode._mth1($outer, r1, r2, dfa1$1);
            if(mark$1[test] == 0)
            {
                mark$1[last$1.elem] = test;
                mark$1[test] = max$1;
                last$1.elem = test;
            }
        }

        public final volatile Object apply(Object v1)
        {
            apply(v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final Inclusion $outer;
        private final IntRef q1$1;
        private final IntRef q2$1;
        private final int max$1;
        private final int mark$1[];
        private final BooleanRef result$1;
        private final IntRef last$1;
        private final DetWordAutom dfa1$1;
        private final DetWordAutom dfa2$1;

            public 
            {
                if(Inclusion.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Inclusion.this;
                    this.q1$1 = q1$1;
                    this.q2$1 = q2$1;
                    this.max$1 = max$1;
                    this.mark$1 = mark$1;
                    this.result$1 = result$1;
                    this.last$1 = last$1;
                    this.dfa1$1 = dfa1$1;
                    this.dfa2$1 = dfa2$1;
                    super();
                    return;
                }
            }
);
                    int ncurrent = mark[current];
                    if(ncurrent != max)
                    {
                        q1.elem = decode1$1($this, ncurrent, dfa1);
                        q2.elem = decode2$1($this, ncurrent, dfa1);
                        current = ncurrent;
                    } else
                    {
                        current = 0;
                    }
                }
                return result.elem;
            }

            public static final int encode$1(Inclusion $this, int q1, int q2, DetWordAutom dfa1$1)
            {
                return 1 + q1 + q2 * dfa1$1.nstates();
            }

            private static final int decode2$1(Inclusion $this, int c, DetWordAutom dfa1$1)
            {
                return (c - 1) / dfa1$1.nstates();
            }

            private static final int decode1$1(Inclusion $this, int c, DetWordAutom dfa1$1)
            {
                return (c - 1) % dfa1$1.nstates();
            }

            public static void $init$(Inclusion inclusion1)
            {
            }
        }

    }

}
