// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   InterProceduralAnalyses.java

package soot.dava.toolkits.base.AST.interProcedural;

import java.io.PrintStream;
import java.util.HashMap;
import java.util.Iterator;
import soot.*;
import soot.dava.DavaBody;
import soot.dava.internal.AST.ASTMethodNode;
import soot.dava.internal.AST.ASTNode;
import soot.dava.toolkits.base.AST.transformations.*;
import soot.dava.toolkits.base.renamer.Renamer;
import soot.dava.toolkits.base.renamer.infoGatheringAnalysis;
import soot.util.Chain;

// Referenced classes of package soot.dava.toolkits.base.AST.interProcedural:
//            ConstantFieldValueFinder

public class InterProceduralAnalyses
{

    public static void applyInterProceduralAnalyses()
    {
        Chain classes = Scene.v().getApplicationClasses();
        if(DEBUG)
            System.out.println("\n\nInvoking redundantFielduseEliminator");
        ConstantFieldValueFinder finder = new ConstantFieldValueFinder(classes);
        HashMap constantValueFields = finder.getFieldsWithConstantValues();
        if(DEBUG)
            finder.printConstantValueFields();
        for(Iterator iterator = classes.iterator(); iterator.hasNext();)
        {
            SootClass s = (SootClass)iterator.next();
            Iterator methodIt = s.methodIterator();
            while(methodIt.hasNext()) 
            {
                SootMethod m = (SootMethod)methodIt.next();
                if(m.hasActiveBody())
                {
                    DavaBody body = (DavaBody)m.getActiveBody();
                    ASTNode AST = (ASTNode)body.getUnits().getFirst();
                    if(AST instanceof ASTMethodNode)
                    {
                        boolean deobfuscate = PhaseOptions.getBoolean(PhaseOptions.v().getPhaseOptions("db.deobfuscate"), "enabled");
                        if(deobfuscate)
                        {
                            if(DEBUG)
                                System.out.println((new StringBuilder()).append("\nSTART CP Class:").append(s.getName()).append(" Method: ").append(m.getName()).toString());
                            AST.apply(new CPApplication((ASTMethodNode)AST, constantValueFields, finder.getClassNameFieldNameToSootFieldMapping()));
                            if(DEBUG)
                                System.out.println((new StringBuilder()).append("DONE CP for ").append(m.getName()).toString());
                        }
                        AST.apply(new SimplifyExpressions());
                        AST.apply(new SimplifyConditions());
                        AST.apply(new EliminateConditions((ASTMethodNode)AST));
                        AST.apply(new UnreachableCodeEliminator(AST));
                        AST.apply(new LocalVariableCleaner(AST));
                        if(deobfuscate)
                        {
                            if(DEBUG)
                                System.out.println("reinvoking analyzeAST");
                            UselessLabelFinder.DEBUG = false;
                            body.analyzeAST();
                        }
                        if(PhaseOptions.getBoolean(PhaseOptions.v().getPhaseOptions("db.renamer"), "enabled"))
                            applyRenamerAnalyses(AST, body);
                        VoidReturnRemover.cleanClass(s);
                    }
                }
            }
        }

    }

    private static void applyRenamerAnalyses(ASTNode AST, DavaBody body)
    {
        infoGatheringAnalysis info = new infoGatheringAnalysis(body);
        AST.apply(info);
        Renamer renamer = new Renamer(info.getHeuristicSet(), (ASTMethodNode)AST);
        renamer.rename();
    }

    private InterProceduralAnalyses()
    {
    }

    public static boolean DEBUG = false;

}
