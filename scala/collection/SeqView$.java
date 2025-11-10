// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   SeqView.scala

package scala.collection;

import scala.collection.generic.CanBuildFrom;
import scala.collection.mutable.Builder;

// Referenced classes of package scala.collection:
//            TraversableView

public final class SeqView$
{

    public CanBuildFrom canBuildFrom()
    {
        return new CanBuildFrom() {

            public TraversableView.NoBuilder apply(TraversableView from)
            {
                return new TraversableView.NoBuilder();
            }

            public TraversableView.NoBuilder apply()
            {
                return new TraversableView.NoBuilder();
            }

            public volatile Builder apply()
            {
                return apply();
            }

            public volatile Builder apply(Object from)
            {
                return apply((TraversableView)from);
            }

        }
;
    }

    private SeqView$()
    {
    }

    public static final SeqView$ MODULE$ = this;

    static 
    {
        new SeqView$();
    }
}
