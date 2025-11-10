// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   PaddleHook.java

package soot.jimple.paddle;

import java.util.Map;
import soot.*;

// Referenced classes of package soot.jimple.paddle:
//            IPaddleTransformer

public class PaddleHook extends SceneTransformer
{

    public PaddleHook(soot.Singletons.Global g)
    {
    }

    public static PaddleHook v()
    {
        return G.v().soot_jimple_paddle_PaddleHook();
    }

    public IPaddleTransformer paddleTransformer()
    {
        if(paddleTransformer == null)
            paddleTransformer = (IPaddleTransformer)instantiate("soot.jimple.paddle.PaddleTransformer");
        return paddleTransformer;
    }

    protected void internalTransform(String phaseName, Map options)
    {
        paddleTransformer().transform(phaseName, options);
    }

    public Object instantiate(String className)
    {
        Object ret;
        try
        {
            ret = Class.forName(className).newInstance();
        }
        catch(ClassNotFoundException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Could not find ").append(className).append(". Did you include Paddle on your Java classpath?").toString());
        }
        catch(InstantiationException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Could not instantiate ").append(className).append(": ").append(e).toString());
        }
        catch(IllegalAccessException e)
        {
            throw new RuntimeException((new StringBuilder()).append("Could not instantiate ").append(className).append(": ").append(e).toString());
        }
        return ret;
    }

    public Object paddleG()
    {
        if(paddleG == null)
            paddleG = instantiate("soot.PaddleG");
        return paddleG;
    }

    public void finishPhases()
    {
        if(paddleTransformer != null)
            paddleTransformer().finishPhases();
    }

    private IPaddleTransformer paddleTransformer;
    private Object paddleG;
}
