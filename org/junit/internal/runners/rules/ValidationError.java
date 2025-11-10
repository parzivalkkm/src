// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ValidationError.java

package org.junit.internal.runners.rules;

import org.junit.runners.model.FrameworkMember;

class ValidationError extends Exception
{

    public ValidationError(FrameworkMember member, Class annotation, String suffix)
    {
        super(String.format("The @%s '%s' %s", new Object[] {
            annotation.getSimpleName(), member.getName(), suffix
        }));
    }
}
