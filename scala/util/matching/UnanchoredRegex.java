// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Regex.scala

package scala.util.matching;

import java.util.regex.Matcher;

public interface UnanchoredRegex
{

    public abstract boolean runMatcher(Matcher matcher);

    public abstract UnanchoredRegex unanchored();
}
