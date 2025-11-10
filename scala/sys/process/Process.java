// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Process.scala

package scala.sys.process;


public interface Process
{

    public abstract int exitValue();

    public abstract void destroy();
}
