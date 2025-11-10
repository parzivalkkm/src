// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   package.scala

package scala.collection;

import scala.collection.generic.CanBuildFrom;
import scala.collection.mutable.Builder;

// Referenced classes of package scala.collection:
//            package$

public final class package
{

    public static CanBuildFrom breakOut(CanBuildFrom canbuildfrom)
    {
        return package$.MODULE$.breakOut(canbuildfrom);
    }

    // Unreferenced inner class scala/collection/package$$anon$1

/* anonymous class */
    public static class .anon._cls1
        implements CanBuildFrom
    {

        public Builder apply(Object from)
        {
            return b$1.apply();
        }

        public Builder apply()
        {
            return b$1.apply();
        }

        private final CanBuildFrom b$1;

            public 
            {
                this.b$1 = b$1;
                super();
            }
    }

}
