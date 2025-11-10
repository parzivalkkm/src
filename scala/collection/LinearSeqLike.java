// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   LinearSeqLike.scala

package scala.collection;

import scala.Function2;
import scala.collection.immutable.List;
import scala.collection.mutable.Builder;

// Referenced classes of package scala.collection:
//            SeqLike, LinearSeq, Iterator, GenSeq, 
//            AbstractIterator, Iterator$

public interface LinearSeqLike
    extends SeqLike
{

    public abstract LinearSeq thisCollection();

    public abstract LinearSeq toCollection(LinearSeqLike linearseqlike);

    public abstract LinearSeq seq();

    public abstract int hashCode();

    public abstract Iterator iterator();

    public abstract boolean corresponds(GenSeq genseq, Function2 function2);

    // Unreferenced inner class scala/collection/LinearSeqLike$$anon$1

/* anonymous class */
    public class .anon._cls1 extends AbstractIterator
    {

        private LinearSeqLike these()
        {
            return these;
        }

        private void these_$eq(LinearSeqLike x$1)
        {
            these = x$1;
        }

        public boolean hasNext()
        {
            return !these().isEmpty();
        }

        public Object next()
        {
            if(!hasNext()) goto _L2; else goto _L1
_L1:
            Object result;
            result = these().head();
            these_$eq((LinearSeqLike)these().tail());
            result;
              goto _L3
_L2:
            Iterator$.MODULE$.empty().next();
_L3:
            return;
        }

        public List toList()
        {
            List xs = these().toList();
            these_$eq((LinearSeqLike)$outer.newBuilder().result());
            return xs;
        }

        private LinearSeqLike these;
        private final LinearSeqLike $outer;

            public 
            {
                if(LinearSeqLike.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = LinearSeqLike.this;
                    super();
                    these = LinearSeqLike.this;
                    return;
                }
            }
    }

}
