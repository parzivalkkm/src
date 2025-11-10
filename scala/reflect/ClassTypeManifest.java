// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ClassManifestDeprecatedApis.scala

package scala.reflect;

import scala.Option;
import scala.collection.immutable.List;
import scala.collection.mutable.*;
import scala.runtime.BoxedUnit;

// Referenced classes of package scala.reflect:
//            ClassTag, ClassManifestDeprecatedApis

public class ClassTypeManifest
    implements ClassTag
{

    public ClassTag wrap()
    {
        return ClassTag.class.wrap(this);
    }

    public Object newArray(int len)
    {
        return ClassTag.class.newArray(this, len);
    }

    public Option unapply(Object x)
    {
        return ClassTag.class.unapply(this, x);
    }

    public Option unapply(byte x)
    {
        return ClassTag.class.unapply(this, x);
    }

    public Option unapply(short x)
    {
        return ClassTag.class.unapply(this, x);
    }

    public Option unapply(char x)
    {
        return ClassTag.class.unapply(this, x);
    }

    public Option unapply(int x)
    {
        return ClassTag.class.unapply(this, x);
    }

    public Option unapply(long x)
    {
        return ClassTag.class.unapply(this, x);
    }

    public Option unapply(float x)
    {
        return ClassTag.class.unapply(this, x);
    }

    public Option unapply(double x)
    {
        return ClassTag.class.unapply(this, x);
    }

    public Option unapply(boolean x)
    {
        return ClassTag.class.unapply(this, x);
    }

    public Option unapply(BoxedUnit x)
    {
        return ClassTag.class.unapply(this, x);
    }

    public boolean canEqual(Object x)
    {
        return ClassTag.class.canEqual(this, x);
    }

    public boolean equals(Object x)
    {
        return ClassTag.class.equals(this, x);
    }

    public int hashCode()
    {
        return ClassTag.class.hashCode(this);
    }

    /**
     * @deprecated Method erasure is deprecated
     */

    public Class erasure()
    {
        return ClassManifestDeprecatedApis.class.erasure(this);
    }

    /**
     * @deprecated Method $less$colon$less is deprecated
     */

    public boolean $less$colon$less(ClassTag that)
    {
        return ClassManifestDeprecatedApis.class.$less$colon$less(this, that);
    }

    /**
     * @deprecated Method $greater$colon$greater is deprecated
     */

    public boolean $greater$colon$greater(ClassTag that)
    {
        return ClassManifestDeprecatedApis.class.$greater$colon$greater(this, that);
    }

    public Class arrayClass(Class tp)
    {
        return ClassManifestDeprecatedApis.class.arrayClass(this, tp);
    }

    /**
     * @deprecated Method arrayManifest is deprecated
     */

    public ClassTag arrayManifest()
    {
        return ClassManifestDeprecatedApis.class.arrayManifest(this);
    }

    /**
     * @deprecated Method newArray2 is deprecated
     */

    public Object[] newArray2(int len)
    {
        return ClassManifestDeprecatedApis.class.newArray2(this, len);
    }

    /**
     * @deprecated Method newArray3 is deprecated
     */

    public Object[][] newArray3(int len)
    {
        return ClassManifestDeprecatedApis.class.newArray3(this, len);
    }

    /**
     * @deprecated Method newArray4 is deprecated
     */

    public Object[][][] newArray4(int len)
    {
        return ClassManifestDeprecatedApis.class.newArray4(this, len);
    }

    /**
     * @deprecated Method newArray5 is deprecated
     */

    public Object[][][][] newArray5(int len)
    {
        return ClassManifestDeprecatedApis.class.newArray5(this, len);
    }

    /**
     * @deprecated Method newWrappedArray is deprecated
     */

    public WrappedArray newWrappedArray(int len)
    {
        return ClassManifestDeprecatedApis.class.newWrappedArray(this, len);
    }

    /**
     * @deprecated Method newArrayBuilder is deprecated
     */

    public ArrayBuilder newArrayBuilder()
    {
        return ClassManifestDeprecatedApis.class.newArrayBuilder(this);
    }

    public String argString()
    {
        return ClassManifestDeprecatedApis.class.argString(this);
    }

    public Class runtimeClass()
    {
        return runtimeClass;
    }

    public List typeArguments()
    {
        return typeArguments;
    }

    public String toString()
    {
        return (new StringBuilder()).append(prefix.isEmpty() ? "" : ((Object) ((new StringBuilder()).append(prefix.get().toString()).append("#").toString()))).append(erasure().isArray() ? "Array" : ((Object) (erasure().getName()))).append(argString()).toString();
    }

    public ClassTypeManifest(Option prefix, Class runtimeClass, List typeArguments)
    {
        this.prefix = prefix;
        this.runtimeClass = runtimeClass;
        this.typeArguments = typeArguments;
        super();
        ClassManifestDeprecatedApis.class.$init$(this);
        ClassTag.class.$init$(this);
    }

    private final Option prefix;
    private final Class runtimeClass;
    private final List typeArguments;
}
