// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassTagTraversableFactory.scala

package scala.collection.generic;

import scala.collection.Traversable;
import scala.collection.mutable.Builder;
import scala.reflect.ClassTag;

// Referenced classes of package scala.collection.generic:
//            GenericClassTagCompanion, CanBuildFrom, GenericClassTagTraversableTemplate

public abstract class ClassTagTraversableFactory extends GenericClassTagCompanion
{
    public class GenericCanBuildFrom
        implements CanBuildFrom
    {

        public Builder apply(Traversable from)
        {
            return ((GenericClassTagTraversableTemplate)from).genericClassTagBuilder(tag);
        }

        public Builder apply()
        {
            return scala$collection$generic$ClassTagTraversableFactory$GenericCanBuildFrom$$$outer().newBuilder(tag);
        }

        public ClassTagTraversableFactory scala$collection$generic$ClassTagTraversableFactory$GenericCanBuildFrom$$$outer()
        {
            return $outer;
        }

        public volatile Builder apply(Object from)
        {
            return apply((Traversable)from);
        }

        private final ClassTag tag;
        public final ClassTagTraversableFactory $outer;

        public GenericCanBuildFrom(ClassTag tag)
        {
            this.tag = tag;
            if(ClassTagTraversableFactory.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = ClassTagTraversableFactory.this;
                super();
                return;
            }
        }
    }


    public ClassTagTraversableFactory()
    {
    }
}
