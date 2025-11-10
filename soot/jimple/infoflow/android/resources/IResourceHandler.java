// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IResourceHandler.java

package soot.jimple.infoflow.android.resources;

import java.io.InputStream;
import java.util.Set;

public interface IResourceHandler
{

    public abstract void handleResourceFile(String s, Set set, InputStream inputstream);
}
