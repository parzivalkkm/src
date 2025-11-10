// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Process.scala

package scala.sys.process;

import java.io.File;
import java.net.URL;
import java.util.Map;
import scala.*;
import scala.collection.Seq;
import scala.runtime.*;
import scala.xml.Elem;

// Referenced classes of package scala.sys.process:
//            ProcessBuilder

public interface ProcessCreation
{

    public abstract ProcessBuilder apply(String s);

    public abstract ProcessBuilder apply(Seq seq);

    public abstract ProcessBuilder apply(String s, Seq seq);

    public abstract ProcessBuilder apply(String s, File file, Seq seq);

    public abstract ProcessBuilder apply(Seq seq, File file, Seq seq1);

    public abstract ProcessBuilder apply(String s, Option option, Seq seq);

    public abstract ProcessBuilder apply(Seq seq, Option option, Seq seq1);

    public abstract ProcessBuilder apply(ProcessBuilder processbuilder);

    public abstract ProcessBuilder.FileBuilder apply(File file);

    public abstract ProcessBuilder.URLBuilder apply(URL url);

    public abstract ProcessBuilder apply(Elem elem);

    public abstract ProcessBuilder apply(boolean flag);

    public abstract ProcessBuilder apply(String s, Function0 function0);

    public abstract Seq applySeq(Seq seq, Function1 function1);

    public abstract ProcessBuilder cat(ProcessBuilder.Source source, Seq seq);

    public abstract ProcessBuilder cat(Seq seq);

    // Unreferenced inner class scala/sys/process/ProcessCreation$$anonfun$cat$1

/* anonymous class */
    public class .anonfun.cat._cls1 extends AbstractFunction1
        implements Serializable
    {

        public final ProcessBuilder apply(ProcessBuilder.Source x$4)
        {
            return x$4.cat();
        }

        public final volatile Object apply(Object v1)
        {
            return apply((ProcessBuilder.Source)v1);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/sys/process/ProcessCreation$$anonfun$cat$2

/* anonymous class */
    public class .anonfun.cat._cls2 extends AbstractFunction2
        implements Serializable
    {

        public final ProcessBuilder apply(ProcessBuilder x$5, ProcessBuilder x$6)
        {
            return x$5.$hash$amp$amp(x$6);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return apply((ProcessBuilder)v1, (ProcessBuilder)v2);
        }

        public static final long serialVersionUID = 0L;

    }


    // Unreferenced inner class scala/sys/process/ProcessCreation$$anonfun$apply$3

/* anonymous class */
    public class .anonfun.apply._cls3 extends AbstractFunction1
        implements Serializable
    {

        public final String apply(Tuple2 x0$1)
        {
            if(x0$1 != null)
                return (String)jpb$1.environment().put(x0$1._1(), x0$1._2());
            else
                throw new MatchError(x0$1);
        }

        public final volatile Object apply(Object v1)
        {
            return apply((Tuple2)v1);
        }

        public static final long serialVersionUID = 0L;
        private final ProcessBuilder jpb$1;

            public 
            {
                this.jpb$1 = jpb$1;
                super();
            }
    }


    // Unreferenced inner class scala/sys/process/ProcessCreation$$anonfun$apply$1

/* anonymous class */
    public class .anonfun.apply._cls1 extends scala.runtime.AbstractFunction0.mcI.sp
        implements Serializable
    {

        public final int apply()
        {
            return apply$mcI$sp();
        }

        public int apply$mcI$sp()
        {
            return value$1 ? 0 : 1;
        }

        public final volatile Object apply()
        {
            return BoxesRunTime.boxToInteger(apply());
        }

        public static final long serialVersionUID = 0L;
        private final boolean value$1;

            public 
            {
                this.value$1 = value$1;
                super();
            }
    }

}
