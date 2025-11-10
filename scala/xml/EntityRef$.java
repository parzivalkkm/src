// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EntityRef.scala

package scala.xml;

import scala.*;
import scala.collection.mutable.StringBuilder;
import scala.runtime.AbstractFunction1;
import scala.runtime.BoxedUnit;

// Referenced classes of package scala.xml:
//            EntityRef

public final class EntityRef$ extends AbstractFunction1
    implements Serializable
{

    public final String toString()
    {
        return "EntityRef";
    }

    public EntityRef apply(String entityName)
    {
        return new EntityRef(entityName);
    }

    public Option unapply(EntityRef x$0)
    {
        return ((Option) (x$0 != null ? new Some(x$0.entityName()) : None$.MODULE$));
    }

    private Object readResolve()
    {
        return MODULE$;
    }

    public volatile Object apply(Object v1)
    {
        return apply((String)v1);
    }

    private EntityRef$()
    {
    }

    public static final EntityRef$ MODULE$ = this;

    static 
    {
        new EntityRef$();
    }

    // Unreferenced inner class scala/xml/EntityRef$$anonfun$text$1

/* anonymous class */
    public class anonfun.text._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final void apply(StringBuilder sb)
        {
            $outer.buildString(sb);
        }

        public final volatile Object apply(Object v1)
        {
            apply((StringBuilder)v1);
            return BoxedUnit.UNIT;
        }

        public static final long serialVersionUID = 0L;
        private final EntityRef $outer;

            public 
            {
                if($outer == null)
                {
                    throw new NullPointerException();
                } else
                {
                    this.$outer = $outer;
                    super();
                    return;
                }
            }
    }

}
