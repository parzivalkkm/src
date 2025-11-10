// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   IPermissionMethodParser.java

package soot.jimple.infoflow.android.data.parsers;

import java.io.IOException;
import java.util.Set;

public interface IPermissionMethodParser
{

    public abstract Set parse()
        throws IOException;
}
