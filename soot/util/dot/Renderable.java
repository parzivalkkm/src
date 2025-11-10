// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Renderable.java

package soot.util.dot;

import java.io.IOException;
import java.io.OutputStream;

public interface Renderable
{

    public abstract void render(OutputStream outputstream, int i)
        throws IOException;
}
