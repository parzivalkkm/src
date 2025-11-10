// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenSetFactory.scala

package scala.collection.generic;

import scala.collection.GenSet;
import scala.collection.mutable.Builder;

// Referenced classes of package scala.collection.generic:
//            GenericCompanion, CanBuildFrom

public abstract class GenSetFactory extends GenericCompanion
{

    public abstract Builder newBuilder();

    public CanBuildFrom setCanBuildFrom()
    {
        return new CanBuildFrom() {

            public Builder apply(GenSet from)
            {
                return $outer.newBuilder();
            }

            public Builder apply()
            {
                return $outer.newBuilder();
            }

            public volatile Builder apply(Object from)
            {
                return apply((GenSet)from);
            }

            private final GenSetFactory $outer;

            public 
            {
                if(GenSetFactory.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = GenSetFactory.this;
                    super();
                    return;
                }
            }
        }
;
    }

    public GenSetFactory()
    {
    }
}
