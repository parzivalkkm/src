// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassManifestDeprecatedApis.scala

package scala.reflect;

import scala.*;
import scala.collection.immutable.List;
import scala.collection.mutable.ArrayBuilder;
import scala.collection.mutable.WrappedArray;
import scala.runtime.AbstractFunction2;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.reflect:
//            OptManifest, ClassTag, NoManifest$

/**
 * @deprecated Interface ClassManifestDeprecatedApis is deprecated
 */

public interface ClassManifestDeprecatedApis
    extends OptManifest
{

    /**
     * @deprecated Method erasure is deprecated
     */

    public abstract Class erasure();

    /**
     * @deprecated Method $less$colon$less is deprecated
     */

    public abstract boolean $less$colon$less(ClassTag classtag);

    /**
     * @deprecated Method $greater$colon$greater is deprecated
     */

    public abstract boolean $greater$colon$greater(ClassTag classtag);

    public abstract boolean canEqual(Object obj);

    public abstract Class arrayClass(Class class1);

    /**
     * @deprecated Method arrayManifest is deprecated
     */

    public abstract ClassTag arrayManifest();

    public abstract Object newArray(int i);

    /**
     * @deprecated Method newArray2 is deprecated
     */

    public abstract Object[] newArray2(int i);

    /**
     * @deprecated Method newArray3 is deprecated
     */

    public abstract Object[][] newArray3(int i);

    /**
     * @deprecated Method newArray4 is deprecated
     */

    public abstract Object[][][] newArray4(int i);

    /**
     * @deprecated Method newArray5 is deprecated
     */

    public abstract Object[][][][] newArray5(int i);

    /**
     * @deprecated Method newWrappedArray is deprecated
     */

    public abstract WrappedArray newWrappedArray(int i);

    /**
     * @deprecated Method newArrayBuilder is deprecated
     */

    public abstract ArrayBuilder newArrayBuilder();

    /**
     * @deprecated Method typeArguments is deprecated
     */

    public abstract List typeArguments();

    public abstract String argString();

    // Unreferenced inner class scala/reflect/ClassManifestDeprecatedApis$$anonfun$subargs$1

/* anonymous class */
    public class .anonfun.subargs._cls1 extends AbstractFunction2
        implements Serializable
    {

        public final boolean apply(OptManifest x0$1, OptManifest x1$1)
        {
            Tuple2 tuple2;
label0:
            {
                boolean flag;
label1:
                {
                    tuple2 = new Tuple2(x0$1, x1$1);
                    if(tuple2 != null && (tuple2._1() instanceof ClassTag))
                    {
                        ClassTag classtag = (ClassTag)tuple2._1();
                        if(tuple2._2() instanceof ClassTag)
                        {
                            ClassTag classtag1 = (ClassTag)tuple2._2();
                            flag = classtag.$less$colon$less(classtag1);
                            break label1;
                        }
                    }
                    if(tuple2 == null)
                        break label0;
                    flag = tuple2._1() == NoManifest$.MODULE$ && tuple2._2() == NoManifest$.MODULE$;
                }
                return flag;
            }
            throw new MatchError(tuple2);
        }

        public final volatile Object apply(Object v1, Object v2)
        {
            return BoxesRunTime.boxToBoolean(apply((OptManifest)v1, (OptManifest)v2));
        }

        public static final long serialVersionUID = 0L;

    }

}
