// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Problem.java

package soot.JastAddJ;


public class Problem
    implements Comparable
{
    public static class Kind
    {

        public static final Kind OTHER = new Kind();
        public static final Kind LEXICAL = new Kind();
        public static final Kind SYNTACTIC = new Kind();
        public static final Kind SEMANTIC = new Kind();


        private Kind()
        {
        }
    }

    public static class Severity
    {

        public static final Severity ERROR = new Severity();
        public static final Severity WARNING = new Severity();


        private Severity()
        {
        }
    }


    public int compareTo(Object o)
    {
        if(o instanceof Problem)
        {
            Problem other = (Problem)o;
            if(!fileName.equals(other.fileName))
                return fileName.compareTo(other.fileName);
            if(line != other.line)
                return line - other.line;
            else
                return message.compareTo(other.message);
        } else
        {
            return 0;
        }
    }

    public int line()
    {
        return line;
    }

    public int column()
    {
        return column;
    }

    public int endLine()
    {
        return endLine;
    }

    public int endColumn()
    {
        return endColumn;
    }

    public String fileName()
    {
        return fileName;
    }

    public void setFileName(String fileName)
    {
        this.fileName = fileName;
    }

    public String message()
    {
        return message;
    }

    public Severity severity()
    {
        return severity;
    }

    public Kind kind()
    {
        return kind;
    }

    public Problem(String fileName, String message)
    {
        line = -1;
        column = -1;
        endLine = -1;
        endColumn = -1;
        severity = Severity.ERROR;
        kind = Kind.OTHER;
        this.fileName = fileName;
        this.message = message;
    }

    public Problem(String fileName, String message, int line)
    {
        this(fileName, message);
        this.line = line;
    }

    public Problem(String fileName, String message, int line, Severity severity)
    {
        this(fileName, message);
        this.line = line;
        this.severity = severity;
    }

    public Problem(String fileName, String message, int line, int column, Severity severity)
    {
        this(fileName, message);
        this.line = line;
        this.column = column;
        this.severity = severity;
    }

    public Problem(String fileName, String message, int line, Severity severity, Kind kind)
    {
        this(fileName, message);
        this.line = line;
        this.kind = kind;
        this.severity = severity;
    }

    public Problem(String fileName, String message, int line, int column, Severity severity, Kind kind)
    {
        this(fileName, message);
        this.line = line;
        this.column = column;
        this.kind = kind;
        this.severity = severity;
    }

    public Problem(String fileName, String message, int line, int column, int endLine, int endColumn, Severity severity, 
            Kind kind)
    {
        this(fileName, message);
        this.line = line;
        this.column = column;
        this.endLine = endLine;
        this.endColumn = endColumn;
        this.kind = kind;
        this.severity = severity;
    }

    public String toString()
    {
        String location = "";
        if(line != -1 && column != -1)
            location = (new StringBuilder()).append(line).append(",").append(column).append(":").toString();
        else
        if(line != -1)
            location = (new StringBuilder()).append(line).append(":").toString();
        String s = "";
        if(kind == Kind.LEXICAL)
            s = "Lexical Error: ";
        else
        if(kind == Kind.SYNTACTIC)
            s = "Syntactic Error: ";
        else
        if(kind == Kind.SEMANTIC)
            s = "Semantic Error: ";
        return (new StringBuilder()).append(fileName).append(":").append(location).append("\n  ").append(s).append(message).toString();
    }

    protected int line;
    protected int column;
    protected int endLine;
    protected int endColumn;
    protected String fileName;
    protected String message;
    protected Severity severity;
    protected Kind kind;
}
