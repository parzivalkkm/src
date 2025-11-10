// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ImplicitConversions.scala

package scala.util.parsing.combinator;

import scala.*;
import scala.collection.immutable.List;
import scala.collection.immutable.Nil$;
import scala.runtime.AbstractFunction1;

// Referenced classes of package scala.util.parsing.combinator:
//            Parsers

public interface ImplicitConversions
{

    public abstract Function1 flatten2(Function2 function2);

    public abstract Function1 flatten3(Function3 function3);

    public abstract Function1 flatten4(Function4 function4);

    public abstract Function1 flatten5(Function5 function5);

    public abstract Function1 headOptionTailToFunList(Function1 function1);

    // Unreferenced inner class scala/util/parsing/combinator/ImplicitConversions$$anonfun$flatten2$1

/* anonymous class */
    public class .anonfun.flatten2._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Parsers..tilde p)
        {
            if(p != null)
                return f$1.apply(p._1(), p._2());
            else
                throw new MatchError(p);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Parsers..tilde)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Function2 f$1;

            public 
            {
                this.f$1 = f$1;
                super();
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/ImplicitConversions$$anonfun$flatten3$1

/* anonymous class */
    public class .anonfun.flatten3._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Parsers..tilde p)
        {
            if(p != null && p._1() != null)
                return f$2.apply(((Parsers..tilde)p._1())._1(), ((Parsers..tilde)p._1())._2(), p._2());
            else
                throw new MatchError(p);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Parsers..tilde)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Function3 f$2;

            public 
            {
                this.f$2 = f$2;
                super();
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/ImplicitConversions$$anonfun$flatten4$1

/* anonymous class */
    public class .anonfun.flatten4._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Parsers..tilde p)
        {
            if(p != null && p._1() != null && ((Parsers..tilde)p._1())._1() != null)
                return f$3.apply(((Parsers..tilde)((Parsers..tilde)p._1())._1())._1(), ((Parsers..tilde)((Parsers..tilde)p._1())._1())._2(), ((Parsers..tilde)p._1())._2(), p._2());
            else
                throw new MatchError(p);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Parsers..tilde)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Function4 f$3;

            public 
            {
                this.f$3 = f$3;
                super();
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/ImplicitConversions$$anonfun$flatten5$1

/* anonymous class */
    public class .anonfun.flatten5._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Parsers..tilde p)
        {
            if(p != null && p._1() != null && ((Parsers..tilde)p._1())._1() != null && ((Parsers..tilde)((Parsers..tilde)p._1())._1())._1() != null)
                return f$4.apply(((Parsers..tilde)((Parsers..tilde)((Parsers..tilde)p._1())._1())._1())._1(), ((Parsers..tilde)((Parsers..tilde)((Parsers..tilde)p._1())._1())._1())._2(), ((Parsers..tilde)((Parsers..tilde)p._1())._1())._2(), ((Parsers..tilde)p._1())._2(), p._2());
            else
                throw new MatchError(p);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Parsers..tilde)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Function5 f$4;

            public 
            {
                this.f$4 = f$4;
                super();
            }
    }


    // Unreferenced inner class scala/util/parsing/combinator/ImplicitConversions$$anonfun$headOptionTailToFunList$1

/* anonymous class */
    public class .anonfun.headOptionTailToFunList._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final Object apply(Parsers..tilde p)
        {
            f$5;
            Object obj1;
            Option option;
            obj1 = p._1();
            option = (Option)p._2();
            if(!(option instanceof Some)) goto _L2; else goto _L1
_L1:
            Object obj;
            Some some = (Some)option;
            obj = (List)some.x();
              goto _L3
_L2:
            None$.MODULE$;
            if(None$.MODULE$ != null) goto _L5; else goto _L4
_L4:
            JVM INSTR pop ;
            if(option == null) goto _L7; else goto _L6
_L5:
            option;
            equals();
            JVM INSTR ifeq 84;
               goto _L7 _L6
_L7:
            obj = Nil$.MODULE$;
_L3:
            ((List) (obj)).$colon$colon(obj1);
            apply();
            return;
_L6:
            throw new MatchError(option);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Parsers..tilde)v1);
        }

        public static final long serialVersionUID = 0L;
        private final Function1 f$5;

            public 
            {
                this.f$5 = f$5;
                super();
            }
    }

}
