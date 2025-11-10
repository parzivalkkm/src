// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Validator.java

package soot.validation;

import java.util.List;

public interface Validator
{

    public abstract void validate(Object obj, List list);

    public abstract boolean isBasicValidator();
}
