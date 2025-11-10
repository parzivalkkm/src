// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PPGError.java

package ppg;


public class PPGError extends Throwable
{

    public PPGError(String file, int lineNum, String errorMsg)
    {
        filename = file;
        line = lineNum;
        error = errorMsg;
    }

    public String getMessage()
    {
        return filename + ":" + line + ": syntax error: " + error;
    }

    private String filename;
    private String error;
    private int line;
}
