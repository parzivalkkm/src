// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Array.scala

package scala;

import scala.collection.generic.CanBuildFrom;
import scala.collection.mutable.ArraySeq$;
import scala.collection.mutable.Builder;

// Referenced classes of package scala:
//            Predef

public class FallbackArrayBuilding
{

    public CanBuildFrom fallbackCanBuildFrom(Predef.DummyImplicit m)
    {
        return new CanBuildFrom() {

            public Builder apply(Object from)
            {
                return ArraySeq$.MODULE$.newBuilder();
            }

            public Builder apply()
            {
                return ArraySeq$.MODULE$.newBuilder();
            }

        }
;
    }

    public FallbackArrayBuilding()
    {
    }
}
