// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   DotGraphCommand.java

package soot.util.dot;

import java.io.IOException;
import java.io.OutputStream;

// Referenced classes of package soot.util.dot:
//            Renderable, DotGraphUtility

public class DotGraphCommand
    implements Renderable
{

    public DotGraphCommand(String cmd)
    {
        command = cmd;
    }

    public void render(OutputStream out, int indent)
        throws IOException
    {
        DotGraphUtility.renderLine(out, command, indent);
    }

    private final String command;
}
