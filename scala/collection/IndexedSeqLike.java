// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IndexedSeqLike.scala

package scala.collection;

import scala.Predef$;
import scala.Serializable;
import scala.collection.mutable.Buffer;
import scala.runtime.BoxedUnit;
import scala.runtime.RichInt$;

// Referenced classes of package scala.collection:
//            SeqLike, IndexedSeq, Iterator, AbstractIterator, 
//            BufferedIterator, Iterator$

public interface IndexedSeqLike
    extends SeqLike
{
    public class Elements extends AbstractIterator
        implements BufferedIterator, Serializable
    {

        public BufferedIterator buffered()
        {
            return BufferedIterator.class.buffered(this);
        }

        private int initialSize()
        {
            return end > start ? end - start : 0;
        }

        private int index()
        {
            return index;
        }

        private void index_$eq(int x$1)
        {
            index = x$1;
        }

        private int available()
        {
            int i = end - index();
            Predef$ predef$ = Predef$.MODULE$;
            return RichInt$.MODULE$.max$extension(i, 0);
        }

        public boolean hasNext()
        {
            return index() < end;
        }

        public Object next()
        {
            Object _tmp = index() < end ? BoxedUnit.UNIT : Iterator$.MODULE$.empty().next();
            Object x = scala$collection$IndexedSeqLike$Elements$$$outer().apply(index());
            index_$eq(index() + 1);
            return x;
        }

        public Object head()
        {
            Object _tmp = index() < end ? BoxedUnit.UNIT : Iterator$.MODULE$.empty().next();
            return scala$collection$IndexedSeqLike$Elements$$$outer().apply(index());
        }

        public Iterator drop(int n)
        {
            return n > 0 ? index() + n < end ? scala$collection$IndexedSeqLike$Elements$$$outer(). new Elements(index() + n, end) : scala$collection$IndexedSeqLike$Elements$$$outer(). new Elements(end, end) : scala$collection$IndexedSeqLike$Elements$$$outer(). new Elements(index(), end);
        }

        public Iterator take(int n)
        {
            return ((Iterator) (n > 0 ? n > available() ? scala$collection$IndexedSeqLike$Elements$$$outer(). new Elements(index(), end) : scala$collection$IndexedSeqLike$Elements$$$outer(). new Elements(index(), index() + n) : Iterator$.MODULE$.empty()));
        }

        public Iterator slice(int from, int until)
        {
            return take(until).drop(from);
        }

        public IndexedSeqLike scala$collection$IndexedSeqLike$Elements$$$outer()
        {
            return $outer;
        }

        public static final long serialVersionUID = 0x185fb5701c26731dL;
        private final int start;
        private final int end;
        private int index;
        public final IndexedSeqLike $outer;

        public Elements(int start, int end)
        {
            this.start = start;
            this.end = end;
            if(IndexedSeqLike.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = IndexedSeqLike.this;
                super();
                BufferedIterator.class.$init$(this);
                index = start;
                return;
            }
        }
    }


    public abstract IndexedSeq seq();

    public abstract int hashCode();

    public abstract IndexedSeq thisCollection();

    public abstract IndexedSeq toCollection(Object obj);

    public abstract Iterator iterator();

    public abstract Buffer toBuffer();
}
