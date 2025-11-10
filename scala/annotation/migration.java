// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   migration.scala

package scala.annotation;

import scala.collection.mutable.StringBuilder;
import scala.runtime.BoxesRunTime;

// Referenced classes of package scala.annotation:
//            Annotation, StaticAnnotation

public final class migration extends Annotation
    implements StaticAnnotation
{

    public migration(String message, String changedIn)
    {
    }

    /**
     * @deprecated Method migration is deprecated
     */

    public migration(int majorVersion, int minorVersion, String message)
    {
        this(message, (new StringBuilder()).append(majorVersion).append(".").append(BoxesRunTime.boxToInteger(minorVersion)).toString());
    }
}
