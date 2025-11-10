// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenMapFactory.scala

package scala.collection.generic;

import scala.collection.GenMap;
import scala.collection.Seq;
import scala.collection.mutable.Builder;
import scala.collection.mutable.MapBuilder;

// Referenced classes of package scala.collection.generic:
//            CanBuildFrom

public abstract class GenMapFactory
{
    public class MapCanBuildFrom
        implements CanBuildFrom
    {

        public Builder apply(GenMap from)
        {
            return scala$collection$generic$GenMapFactory$MapCanBuildFrom$$$outer().newBuilder();
        }

        public Builder apply()
        {
            return scala$collection$generic$GenMapFactory$MapCanBuildFrom$$$outer().newBuilder();
        }

        public GenMapFactory scala$collection$generic$GenMapFactory$MapCanBuildFrom$$$outer()
        {
            return $outer;
        }

        public volatile Builder apply(Object from)
        {
            return apply((GenMap)from);
        }

        public final GenMapFactory $outer;

        public MapCanBuildFrom()
        {
            if(GenMapFactory.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = GenMapFactory.this;
                super();
                return;
            }
        }
    }


    public abstract GenMap empty();

    public GenMap apply(Seq elems)
    {
        return (GenMap)((Builder)newBuilder().$plus$plus$eq(elems)).result();
    }

    public Builder newBuilder()
    {
        return new MapBuilder(empty());
    }

    public GenMapFactory()
    {
    }
}
