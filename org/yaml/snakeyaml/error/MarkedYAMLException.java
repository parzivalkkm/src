// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   MarkedYAMLException.java

package org.yaml.snakeyaml.error;


// Referenced classes of package org.yaml.snakeyaml.error:
//            YAMLException, Mark

public class MarkedYAMLException extends YAMLException
{

    protected MarkedYAMLException(String context, Mark contextMark, String problem, Mark problemMark, String note)
    {
        this(context, contextMark, problem, problemMark, note, null);
    }

    protected MarkedYAMLException(String context, Mark contextMark, String problem, Mark problemMark, String note, Throwable cause)
    {
        super((new StringBuilder()).append(context).append("; ").append(problem).append("; ").append(problemMark).toString(), cause);
        this.context = context;
        this.contextMark = contextMark;
        this.problem = problem;
        this.problemMark = problemMark;
        this.note = note;
    }

    protected MarkedYAMLException(String context, Mark contextMark, String problem, Mark problemMark)
    {
        this(context, contextMark, problem, problemMark, null, null);
    }

    protected MarkedYAMLException(String context, Mark contextMark, String problem, Mark problemMark, Throwable cause)
    {
        this(context, contextMark, problem, problemMark, null, cause);
    }

    public String getMessage()
    {
        return toString();
    }

    public String toString()
    {
        StringBuilder lines = new StringBuilder();
        if(context != null)
        {
            lines.append(context);
            lines.append("\n");
        }
        if(contextMark != null && (problem == null || problemMark == null || contextMark.getName().equals(problemMark.getName()) || contextMark.getLine() != problemMark.getLine() || contextMark.getColumn() != problemMark.getColumn()))
        {
            lines.append(contextMark);
            lines.append("\n");
        }
        if(problem != null)
        {
            lines.append(problem);
            lines.append("\n");
        }
        if(problemMark != null)
        {
            lines.append(problemMark);
            lines.append("\n");
        }
        if(note != null)
        {
            lines.append(note);
            lines.append("\n");
        }
        return lines.toString();
    }

    public String getContext()
    {
        return context;
    }

    public Mark getContextMark()
    {
        return contextMark;
    }

    public String getProblem()
    {
        return problem;
    }

    public Mark getProblemMark()
    {
        return problemMark;
    }

    private static final long serialVersionUID = 0x81716c7c7342e623L;
    private final String context;
    private final Mark contextMark;
    private final String problem;
    private final Mark problemMark;
    private final String note;
}
