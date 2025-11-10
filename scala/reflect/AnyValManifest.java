// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Manifest.scala

package scala.reflect;

import scala.Option;
import scala.collection.immutable.List;
import scala.collection.mutable.ArrayBuilder;
import scala.collection.mutable.WrappedArray;
import scala.runtime.BoxedUnit;

// Referenced classes of package scala.reflect:
//            Manifest, package$, ManifestFactory$, ClassTag

public abstract class AnyValManifest
    implements Manifest
{

    public List typeArguments()
    {
        return Manifest.class.typeArguments(this);
    }

    public Manifest arrayManifest()
    {
        return Manifest.class.arrayManifest(this);
    }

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

    /**
     * @deprecated Method erasure is deprecated
     */

    public Class erasure()
    {
        return ClassManifestDeprecatedApis.class.erasure(this);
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

    public String toString()
    {
        return toString;
    }

    public boolean $less$colon$less(ClassTag that)
    {
        return that == this || that == package$.MODULE$.Manifest().Any() || that == package$.MODULE$.Manifest().AnyVal();
    }

    public boolean canEqual(Object other)
    {
        boolean flag;
        if(other instanceof AnyValManifest)
            flag = true;
        else
            flag = false;
        return flag;
    }

    public boolean equals(Object that)
    {
        return this == that;
    }

    public int hashCode()
    {
        return hashCode;
    }

    public volatile ClassTag arrayManifest()
    {
        return arrayManifest();
    }

    public AnyValManifest(String toString)
    {
        this.toString = toString;
        super();
        ClassManifestDeprecatedApis.class.$init$(this);
        ClassTag.class.$init$(this);
        Manifest.class.$init$(this);
    }

    private final String toString;
    private final int hashCode = System.identityHashCode(this);
}
