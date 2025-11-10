// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   CFGOptionMatcher.java

package soot.util.cfgcmd;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.CompilationDeathException;

public class CFGOptionMatcher
{
    public static abstract class CFGOption
    {

        public String name()
        {
            return name;
        }

        private final String name;

        protected CFGOption(String name)
        {
            this.name = name;
        }
    }


    public CFGOptionMatcher(CFGOption options[])
    {
        this.options = options;
    }

    public CFGOption match(String quarry)
        throws CompilationDeathException
    {
        String uncasedQuarry = quarry.toLowerCase();
        int match = -1;
        for(int i = 0; i < options.length; i++)
        {
            String uncasedName = options[i].name().toLowerCase();
            if(!uncasedName.startsWith(uncasedQuarry))
                continue;
            if(match == -1)
            {
                match = i;
            } else
            {
                logger.debug((new StringBuilder()).append("").append(quarry).append(" is ambiguous; it matches ").append(options[match].name()).append(" and ").append(options[i].name()).toString());
                throw new CompilationDeathException(0, "Option parse error");
            }
        }

        if(match == -1)
        {
            logger.debug((new StringBuilder()).append("\"").append(quarry).append("\" does not match any value.").toString());
            throw new CompilationDeathException(0, "Option parse error");
        } else
        {
            return options[match];
        }
    }

    public String help(int initialIndent, int rightMargin, int hangingIndent)
    {
        StringBuilder newLineBuf = new StringBuilder(2 + rightMargin);
        newLineBuf.append('\n');
        if(hangingIndent < 0)
            hangingIndent = 0;
        for(int i = 0; i < hangingIndent; i++)
            newLineBuf.append(' ');

        String newLine = newLineBuf.toString();
        StringBuilder result = new StringBuilder();
        int lineLength = 0;
        for(int i = 0; i < initialIndent; i++)
        {
            lineLength++;
            result.append(' ');
        }

        for(int i = 0; i < options.length; i++)
        {
            if(i > 0)
            {
                result.append('|');
                lineLength++;
            }
            String name = options[i].name();
            int nameLength = name.length();
            if(lineLength + nameLength > rightMargin)
            {
                result.append(newLine);
                lineLength = hangingIndent;
            }
            result.append(name);
            lineLength += nameLength;
        }

        return result.toString();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/util/cfgcmd/CFGOptionMatcher);
    private final CFGOption options[];

}
