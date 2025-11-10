// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   StdErrorQueue.java

package polyglot.util;

import java.io.*;
import java.util.StringTokenizer;

// Referenced classes of package polyglot.util:
//            AbstractErrorQueue, ErrorInfo, Position

public class StdErrorQueue extends AbstractErrorQueue
{

    public StdErrorQueue(PrintStream err, int limit, String name)
    {
        super(limit, name);
        this.err = err;
    }

    public void displayError(ErrorInfo e)
    {
        String message = e.getErrorKind() == 0 ? e.getErrorString() + " -- " + e.getMessage() : e.getMessage();
        Position position = e.getPosition();
        String prefix = position == null ? name : position.nameAndLineString();
        int width = 0;
        err.print(prefix + ":");
        width += prefix.length() + 1;
        int lmargin = 4;
        int rmargin = 78;
        StringTokenizer lines = new StringTokenizer(message, "\n", true);
        boolean needNewline = false;
        do
        {
            if(!lines.hasMoreTokens())
                break;
            String line = lines.nextToken();
            if(line.indexOf("\n") < 0)
            {
                for(StringTokenizer st = new StringTokenizer(line, " "); st.hasMoreTokens();)
                {
                    String s = st.nextToken();
                    if(width + s.length() + 1 > rmargin)
                    {
                        err.println();
                        for(int i = 0; i < lmargin; i++)
                            err.print(" ");

                        width = lmargin;
                    } else
                    {
                        err.print(" ");
                        width++;
                    }
                    err.print(s);
                    width += s.length();
                }

                needNewline = true;
            } else
            {
                err.println();
                needNewline = false;
            }
            width = lmargin;
            if(lines.hasMoreTokens())
            {
                int i = 0;
                while(i < lmargin) 
                {
                    err.print(" ");
                    i++;
                }
            } else
            if(needNewline)
                err.println();
        } while(true);
        if(position != null)
            showError(position);
    }

    protected void tooManyErrors(ErrorInfo lastError)
    {
        Position position = lastError.getPosition();
        String prefix = position == null ? "" : position.file() + ": ";
        err.println(prefix + "Too many errors.  Aborting compilation.");
    }

    protected Reader reader(Position pos)
        throws IOException
    {
        if(pos.file() != null && pos.line() != -1)
            return new FileReader(pos.file());
        else
            return null;
    }

    private void showError(Position pos)
    {
        Reader r;
        r = reader(pos);
        if(r == null)
            return;
        try
        {
            LineNumberReader reader = new LineNumberReader(r);
            String s;
            for(s = null; reader.getLineNumber() < pos.line(); s = reader.readLine());
            if(s != null)
            {
                err.println(s);
                showErrorIndicator(pos, reader.getLineNumber(), s);
                if(pos.endLine() != pos.line() && pos.endLine() != -1 && pos.endLine() != -2)
                {
                    if(pos.endLine() - pos.line() > 1)
                    {
                        for(int j = 0; j < s.length() && Character.isWhitespace(s.charAt(j)); j++)
                            err.print(s.charAt(j));

                        err.println("...");
                    }
                    while(reader.getLineNumber() < pos.endLine()) 
                        s = reader.readLine();
                    if(s != null)
                    {
                        err.println(s);
                        showErrorIndicator(pos, reader.getLineNumber(), s);
                    }
                }
            }
            reader.close();
            err.println();
        }
        catch(IOException e) { }
        return;
    }

    protected void showErrorIndicator(Position pos, int lineNum, String s)
    {
        if(pos.column() == -1)
            return;
        int i;
        for(i = 0; i < s.length() && Character.isWhitespace(s.charAt(i)); err.print(s.charAt(i++)));
        int startIndAt = i;
        int stopIndAt = s.length() - 1;
        if(pos.line() == lineNum)
            startIndAt = pos.column();
        if(pos.endLine() == lineNum)
            stopIndAt = pos.endColumn() - 1;
        if(stopIndAt < startIndAt)
            stopIndAt = startIndAt;
        if(pos.endColumn() == -1 || pos.endColumn() == -2)
            stopIndAt = startIndAt;
        for(; i <= stopIndAt; i++)
        {
            char c = '-';
            if(i < startIndAt)
                c = ' ';
            if(i < s.length() && s.charAt(i) == '\t')
                c = '\t';
            if(i == startIndAt && pos.line() == lineNum)
                c = '^';
            if(i == stopIndAt && pos.endLine() == lineNum)
                c = '^';
            err.print(c);
        }

        err.println();
    }

    public void flush()
    {
        if(!flushed && errorCount() > 0)
            err.println(errorCount() + " error" + (errorCount() <= 1 ? "." : "s."));
        super.flush();
    }

    private PrintStream err;
}
