// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   ShimpleBody.java

package soot.shimple;

import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import soot.Body;
import soot.SootMethod;
import soot.jimple.*;
import soot.options.Options;
import soot.options.ShimpleOptions;
import soot.shimple.internal.SPatchingChain;
import soot.shimple.internal.ShimpleBodyBuilder;
import soot.util.HashChain;

// Referenced classes of package soot.shimple:
//            Shimple

public class ShimpleBody extends StmtBody
{

    ShimpleBody(SootMethod m, Map options)
    {
        super(m);
        isSSA = false;
        this.options = new ShimpleOptions(options);
        setSSA(true);
        unitChain = new SPatchingChain(this, new HashChain());
        sbb = new ShimpleBodyBuilder(this);
    }

    ShimpleBody(Body body, Map options)
    {
        super(body.getMethod());
        isSSA = false;
        if(!(body instanceof JimpleBody) && !(body instanceof ShimpleBody))
            throw new RuntimeException((new StringBuilder()).append("Cannot construct ShimpleBody from given Body type: ").append(body.getClass()).toString());
        if(Options.v().verbose())
            logger.debug((new StringBuilder()).append("[").append(getMethod().getName()).append("] Constructing ShimpleBody...").toString());
        this.options = new ShimpleOptions(options);
        unitChain = new SPatchingChain(this, new HashChain());
        importBodyContentsFrom(body);
        sbb = new ShimpleBodyBuilder(this);
        rebuild(body instanceof ShimpleBody);
    }

    public void rebuild()
    {
        rebuild(true);
    }

    public void rebuild(boolean hasPhiNodes)
    {
        sbb.transform();
        setSSA(true);
    }

    public JimpleBody toJimpleBody()
    {
        ShimpleBody sBody = (ShimpleBody)clone();
        sBody.eliminateNodes();
        JimpleBody jBody = Jimple.v().newBody(sBody.getMethod());
        jBody.importBodyContentsFrom(sBody);
        return jBody;
    }

    public void eliminatePhiNodes()
    {
        sbb.preElimOpt();
        sbb.eliminatePhiNodes();
        sbb.postElimOpt();
        setSSA(false);
    }

    public void eliminatePiNodes()
    {
        sbb.eliminatePiNodes();
    }

    public void eliminateNodes()
    {
        sbb.preElimOpt();
        sbb.eliminatePhiNodes();
        if(options.extended())
            sbb.eliminatePiNodes();
        sbb.postElimOpt();
        setSSA(false);
    }

    public Object clone()
    {
        Body b = Shimple.v().newBody(getMethodUnsafe());
        b.importBodyContentsFrom(this);
        return b;
    }

    public Object clone(boolean noLocalsClone)
    {
        Body b = Shimple.v().newBody(getMethod());
        b.importBodyContentsFrom(this, true);
        return b;
    }

    public void setSSA(boolean isSSA)
    {
        this.isSSA = isSSA;
    }

    public boolean isSSA()
    {
        return isSSA;
    }

    public boolean isExtendedSSA()
    {
        return options.extended();
    }

    public ShimpleOptions getOptions()
    {
        return options;
    }

    public void makeUniqueLocalNames()
    {
        sbb.makeUniqueLocalNames();
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/shimple/ShimpleBody);
    protected ShimpleOptions options;
    protected ShimpleBodyBuilder sbb;
    protected boolean isSSA;

}
