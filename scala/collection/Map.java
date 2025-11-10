// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Map.scala

package scala.collection;

import scala.*;

// Referenced classes of package scala.collection:
//            Iterable, GenMap, MapLike, AbstractMap, 
//            Iterator

public interface Map
    extends Iterable, GenMap, MapLike
{
    public static abstract class WithDefault extends AbstractMap
        implements Serializable
    {

        public int size()
        {
            return underlying.size();
        }

        public Option get(Object key)
        {
            return underlying.get(key);
        }

        public Iterator iterator()
        {
            return underlying.iterator();
        }

        public Object _mthdefault(Object key)
        {
            return d.apply(key);
        }

        private final Map underlying;
        private final Function1 d;

        public WithDefault(Map underlying, Function1 d)
        {
            this.underlying = underlying;
            this.d = d;
            super();
        }
    }


    public abstract Map empty();

    public abstract Map seq();
}
