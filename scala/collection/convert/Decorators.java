// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Decorators.scala

package scala.collection.convert;

import java.util.*;
import scala.Function0;
import scala.collection.*;
import scala.collection.mutable.Map;

// Referenced classes of package scala.collection.convert:
//            WrapAsJava

public interface Decorators
{
    public class AsJava
    {

        public Object asJava()
        {
            return op.apply();
        }

        public Decorators scala$collection$convert$Decorators$AsJava$$$outer()
        {
            return $outer;
        }

        private final Function0 op;
        public final Decorators $outer;

        public AsJava(Function0 op)
        {
            this.op = op;
            if(Decorators.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Decorators.this;
                super();
                return;
            }
        }
    }

    public class AsScala
    {

        public Object asScala()
        {
            return op.apply();
        }

        public Decorators scala$collection$convert$Decorators$AsScala$$$outer()
        {
            return $outer;
        }

        private final Function0 op;
        public final Decorators $outer;

        public AsScala(Function0 op)
        {
            this.op = op;
            if(Decorators.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Decorators.this;
                super();
                return;
            }
        }
    }

    public class AsJavaCollection
    {

        public Collection asJavaCollection()
        {
            return JavaConversions$.MODULE$.asJavaCollection(i);
        }

        public Decorators scala$collection$convert$Decorators$AsJavaCollection$$$outer()
        {
            return $outer;
        }

        private final Iterable i;
        public final Decorators $outer;

        public AsJavaCollection(Iterable i)
        {
            this.i = i;
            if(Decorators.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Decorators.this;
                super();
                return;
            }
        }
    }

    public class AsJavaDictionary
    {

        public Dictionary asJavaDictionary()
        {
            return JavaConversions$.MODULE$.asJavaDictionary(m);
        }

        public Decorators scala$collection$convert$Decorators$AsJavaDictionary$$$outer()
        {
            return $outer;
        }

        private final Map m;
        public final Decorators $outer;

        public AsJavaDictionary(Map m)
        {
            this.m = m;
            if(Decorators.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Decorators.this;
                super();
                return;
            }
        }
    }

    public class AsJavaEnumeration
    {

        public Enumeration asJavaEnumeration()
        {
            return JavaConversions$.MODULE$.asJavaEnumeration(i);
        }

        public Decorators scala$collection$convert$Decorators$AsJavaEnumeration$$$outer()
        {
            return $outer;
        }

        private final Iterator i;
        public final Decorators $outer;

        public AsJavaEnumeration(Iterator i)
        {
            this.i = i;
            if(Decorators.this == null)
            {
                throw new NullPointerException();
            } else
            {
                this.$outer = Decorators.this;
                super();
                return;
            }
        }
    }

}
