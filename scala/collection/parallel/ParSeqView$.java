// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParSeqView.scala

package scala.collection.parallel;

import scala.collection.generic.CanCombineFrom;
import scala.collection.mutable.Builder;

// Referenced classes of package scala.collection.parallel:
//            ParSeqView, Combiner

public final class ParSeqView$
{

    public CanCombineFrom canBuildFrom()
    {
        return new CanCombineFrom() {

            public ParSeqView.NoCombiner apply(ParSeqView from)
            {
                return new ParSeqView.NoCombiner() {

                }
;
            }

            public ParSeqView.NoCombiner apply()
            {
                return new ParSeqView.NoCombiner() {

                }
;
            }

            public volatile Builder apply()
            {
                return apply();
            }

            public volatile Combiner apply()
            {
                return apply();
            }

            public volatile Builder apply(Object from)
            {
                return apply((ParSeqView)from);
            }

            public volatile Combiner apply(Object from)
            {
                return apply((ParSeqView)from);
            }

        }
;
    }

    private ParSeqView$()
    {
    }

    public static final ParSeqView$ MODULE$ = this;

    static 
    {
        new ParSeqView$();
    }
}
