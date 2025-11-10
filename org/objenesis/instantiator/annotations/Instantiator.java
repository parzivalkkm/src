// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Instantiator.java

package org.objenesis.instantiator.annotations;

import java.lang.annotation.Annotation;

// Referenced classes of package org.objenesis.instantiator.annotations:
//            Typology

public interface Instantiator
    extends Annotation
{

    public abstract Typology value();
}
