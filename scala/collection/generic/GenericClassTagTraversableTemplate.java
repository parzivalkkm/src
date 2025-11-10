// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   GenericClassTagTraversableTemplate.scala

package scala.collection.generic;

import scala.collection.mutable.Builder;
import scala.reflect.ClassTag;

// Referenced classes of package scala.collection.generic:
//            HasNewBuilder, GenericClassTagCompanion

public interface GenericClassTagTraversableTemplate
    extends HasNewBuilder
{

    public abstract ClassTag tag();

    public abstract GenericClassTagCompanion classTagCompanion();

    public abstract Builder genericClassTagBuilder(ClassTag classtag);

    /**
     * @deprecated Method classManifestCompanion is deprecated
     */

    public abstract GenericClassTagCompanion classManifestCompanion();

    /**
     * @deprecated Method genericClassManifestBuilder is deprecated
     */

    public abstract Builder genericClassManifestBuilder(ClassTag classtag);
}
