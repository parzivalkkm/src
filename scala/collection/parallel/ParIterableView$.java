// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ParIterableView.scala

package scala.collection.parallel;

import scala.collection.generic.CanCombineFrom;
import scala.collection.mutable.Builder;

// Referenced classes of package scala.collection.parallel:
//            ParIterableView, Combiner

public final class ParIterableView$
{

    public CanCombineFrom canBuildFrom()
    {
        return new CanCombineFrom() {

            public ParIterableView.NoCombiner apply(ParIterableView from)
            {
                return new ParIterableView.NoCombiner() {

                }
;
            }

            public ParIterableView.NoCombiner apply()
            {
                return new ParIterableView.NoCombiner() {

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
                return apply((ParIterableView)from);
            }

            public volatile Combiner apply(Object from)
            {
                return apply((ParIterableView)from);
            }

        }
;
    }

    private ParIterableView$()
    {
    }

    public static final ParIterableView$ MODULE$ = this;

    static 
    {
        new ParIterableView$();
    }
}
