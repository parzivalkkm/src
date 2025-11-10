// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Product.scala

package scala;

import scala.collection.AbstractIterator;
import scala.collection.Iterator;

// Referenced classes of package scala:
//            Equals

public interface Product
    extends Equals
{

    public abstract Object productElement(int i);

    public abstract int productArity();

    public abstract Iterator productIterator();

    public abstract String productPrefix();

    // Unreferenced inner class scala/Product$$anon$1

/* anonymous class */
    public class .anon._cls1 extends AbstractIterator
    {

        private int c()
        {
            return c;
        }

        private void c_$eq(int x$1)
        {
            c = x$1;
        }

        private int cmax()
        {
            return cmax;
        }

        public boolean hasNext()
        {
            return c() < cmax();
        }

        public Object next()
        {
            Object result = $outer.productElement(c());
            c_$eq(c() + 1);
            return result;
        }

        private int c;
        private final int cmax;
        private final Product $outer;

            public 
            {
                if(Product.this == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = Product.this;
                    super();
                    c = 0;
                    cmax = productArity();
                    return;
                }
            }
    }

}
