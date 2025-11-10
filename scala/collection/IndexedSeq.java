// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndexedSeq.scala

package scala.collection;

import scala.collection.generic.GenTraversableFactory;
import scala.collection.generic.GenericCompanion;
import scala.collection.mutable.Builder;

// Referenced classes of package scala.collection:
//            Seq, IndexedSeqLike, IndexedSeq$

public interface IndexedSeq
    extends Seq, IndexedSeqLike
{

    public abstract GenericCompanion companion();

    public abstract IndexedSeq seq();

    // Unreferenced inner class scala/collection/IndexedSeq$$anon$1

/* anonymous class */
    public static class .anon._cls1 extends scala.collection.generic.GenTraversableFactory.GenericCanBuildFrom
    {

        public Builder apply()
        {
            return IndexedSeq$.MODULE$.newBuilder();
        }

    }

}
