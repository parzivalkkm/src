// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   cmdInfoflow.java

package soot.jimple.infoflow;

import java.io.PrintStream;
import java.util.*;
import soot.jimple.infoflow.util.ArgParser;

// Referenced classes of package soot.jimple.infoflow:
//            Infoflow, IInfoflow

public class cmdInfoflow
{

    public cmdInfoflow()
    {
    }

    public static void main(String args[])
    {
        ArgParser parser = new ArgParser();
        if(args.length > 0 && Arrays.asList(args).contains(ArgParser.METHODKEYWORD))
        {
            List inputArgs = parser.parseClassArguments(args);
            if(inputArgs.get(0) == null || inputArgs.size() < 3)
            {
                System.err.println("Arguments could not be parsed!");
                return;
            }
            IInfoflow infoflow = new Infoflow();
            infoflow.computeInfoflow((String)((List)inputArgs.get(3)).get(0), "", (Collection)inputArgs.get(0), (Collection)inputArgs.get(1), (Collection)inputArgs.get(2));
        }
    }
}
