// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ExternalSources.scala

package scala.xml.parsing;

import scala.io.Source;

public interface ExternalSources
{

    public abstract Source externalSource(String s);
}
