// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Parse.java

package soot.jimple.parser;

import java.io.*;
import java.util.HashMap;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.Scene;
import soot.SootClass;
import soot.jimple.parser.lexer.Lexer;
import soot.jimple.parser.lexer.LexerException;
import soot.jimple.parser.node.Start;
import soot.jimple.parser.parser.Parser;
import soot.jimple.parser.parser.ParserException;
import soot.util.EscapedReader;

// Referenced classes of package soot.jimple.parser:
//            Walker, BodyExtractorWalker

/**
 * @deprecated Class Parse is deprecated
 */

public class Parse
{

    public Parse()
    {
    }

    public static SootClass parse(InputStream istream, SootClass sc)
    {
        Start tree = null;
        Parser p = new Parser(new Lexer(new PushbackReader(new EscapedReader(new BufferedReader(new InputStreamReader(istream))), 1024)));
        try
        {
            tree = p.parse();
        }
        catch(ParserException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Parser exception occurred: ").append(e).toString());
        }
        catch(LexerException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Lexer exception occurred: ").append(e).toString());
        }
        catch(IOException e)
        {
            throw new RuntimeException((new StringBuilder()).append("IOException occurred: ").append(e).toString());
        }
        Walker w;
        if(sc == null)
            w = new Walker(null);
        else
            w = new BodyExtractorWalker(sc, null, new HashMap());
        tree.apply(w);
        return w.getSootClass();
    }

    public static void main(String args[])
        throws Exception
    {
        boolean verbose = false;
        if(args.length < 1)
        {
            logger.debug("usage: java Parse [options] jimple_file [jimple_file ...]");
            System.exit(0);
        }
        Scene.v().setPhantomRefs(true);
        String args1[] = args;
        int i = args1.length;
        for(int j = 0; j < i; j++)
        {
            String arg = args1[j];
            if(arg.startsWith("-"))
            {
                arg = arg.substring(1);
                if(!arg.equals("d") && arg.equals("v"))
                    verbose = true;
                continue;
            }
            InputStream inFile;
            try
            {
                if(verbose)
                    logger.debug((new StringBuilder()).append(" ... looking for ").append(arg).toString());
                inFile = new FileInputStream(arg);
            }
            catch(FileNotFoundException e)
            {
                if(arg.endsWith(".jimple"))
                {
                    logger.debug((new StringBuilder()).append(" *** can't find ").append(arg).toString());
                    continue;
                }
                arg = (new StringBuilder()).append(arg).append(".jimple").toString();
                try
                {
                    if(verbose)
                        logger.debug((new StringBuilder()).append(" ... looking for ").append(arg).toString());
                    inFile = new BufferedInputStream(new FileInputStream(arg));
                }
                catch(FileNotFoundException ee)
                {
                    logger.debug((new StringBuilder()).append(" *** can't find ").append(arg).toString());
                    continue;
                }
            }
            Parser p = new Parser(new Lexer(new PushbackReader(new InputStreamReader(inFile), 1024)));
            Start tree = p.parse();
            tree.apply(new Walker(null));
        }

    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/parser/Parse);
    private static final String EXT = ".jimple";
    private static final String USAGE = "usage: java Parse [options] jimple_file [jimple_file ...]";

}
