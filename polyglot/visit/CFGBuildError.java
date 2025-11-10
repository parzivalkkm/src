// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CFGBuildError.java

package polyglot.visit;

import polyglot.util.InternalCompilerError;
import polyglot.util.Position;

public class CFGBuildError extends InternalCompilerError
{

    public CFGBuildError(String msg)
    {
        super(msg);
    }

    public CFGBuildError(Position position, String msg)
    {
        super(position, msg);
    }

    public CFGBuildError(String msg, Position position)
    {
        super(msg, position);
    }
}
