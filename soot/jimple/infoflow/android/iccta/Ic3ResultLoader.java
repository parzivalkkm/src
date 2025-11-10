// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   Ic3ResultLoader.java

package soot.jimple.infoflow.android.iccta;

import com.google.protobuf.Message;
import com.google.protobuf.TextFormat;
import java.io.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// Referenced classes of package soot.jimple.infoflow.android.iccta:
//            App, LoggingPoint, Intent, Ic3Data

public class Ic3ResultLoader
{

    public Ic3ResultLoader()
    {
    }

    public static App load(String resultConfigPath)
    {
        FileInputStream inputStream;
        Throwable throwable;
        inputStream = new FileInputStream(resultConfigPath);
        throwable = null;
        Ic3Data.Application application;
        try
        {
            if(resultConfigPath.endsWith(".dat"))
            {
                application = Ic3Data.Application.parseFrom(inputStream);
            } else
            {
                Ic3Data.Application.Builder builder = Ic3Data.Application.newBuilder();
                InputStreamReader reader = new InputStreamReader(inputStream);
                TextFormat.merge(reader, builder);
                application = builder.build();
            }
        }
        catch(Throwable throwable2)
        {
            throwable = throwable2;
            throw throwable2;
        }
        if(inputStream != null)
            if(throwable != null)
                try
                {
                    inputStream.close();
                }
                catch(Throwable throwable1)
                {
                    throwable.addSuppressed(throwable1);
                }
            else
                inputStream.close();
        break MISSING_BLOCK_LABEL_166;
        Exception exception1;
        exception1;
        if(inputStream != null)
            if(throwable != null)
                try
                {
                    inputStream.close();
                }
                catch(Throwable throwable3)
                {
                    throwable.addSuppressed(throwable3);
                }
            else
                inputStream.close();
        throw exception1;
        IOException exception;
        exception;
        logger.error((new StringBuilder()).append("Problem opening or reading from file ").append(resultConfigPath).toString(), exception);
        return null;
        Set loggingPoints = new HashSet();
        App result = new App("IC3", application.getName());
        result.setComponentList(application.getComponentsList());
        for(Iterator iterator = application.getComponentsList().iterator(); iterator.hasNext();)
        {
            Ic3Data.Application.Component component = (Ic3Data.Application.Component)iterator.next();
            Iterator iterator1 = component.getExitPointsList().iterator();
            while(iterator1.hasNext()) 
            {
                Ic3Data.Application.Component.ExitPoint exitPoint = (Ic3Data.Application.Component.ExitPoint)iterator1.next();
                LoggingPoint loggingPoint = new LoggingPoint(result);
                Ic3Data.Application.Component.Instruction instruction = exitPoint.getInstruction();
                loggingPoint.setCallerMethodSignature(instruction.getMethod());
                loggingPoint.setStmtSequence(instruction.getId());
                String stmt = instruction.getStatement();
                int startPos = stmt.indexOf("<");
                int endPos = stmt.lastIndexOf(">");
                loggingPoint.setCalleeMethodSignature(stmt.substring(startPos, endPos + 1));
                Set intents = new HashSet();
                loggingPoint.setIntents(intents);
                Intent destinationIntent;
label0:
                for(Iterator iterator2 = exitPoint.getIntentsList().iterator(); iterator2.hasNext(); intents.add(destinationIntent))
                {
                    Ic3Data.Application.Component.ExitPoint.Intent intent = (Ic3Data.Application.Component.ExitPoint.Intent)iterator2.next();
                    destinationIntent = new Intent(result, loggingPoint);
                    String componentPackage = null;
                    String componentClass = null;
                    Set categories = new HashSet();
                    Set extras = new HashSet();
                    Set flags = new HashSet();
                    Iterator iterator3 = intent.getAttributesList().iterator();
                    do
                        if(iterator3.hasNext())
                        {
                            Ic3Data.Attribute attribute = (Ic3Data.Attribute)iterator3.next();
                            static class _cls1
                            {

                                static final int $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[];

                                static 
                                {
                                    $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind = new int[Ic3Data.AttributeKind.values().length];
                                    try
                                    {
                                        $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.PACKAGE.ordinal()] = 1;
                                    }
                                    catch(NoSuchFieldError nosuchfielderror) { }
                                    try
                                    {
                                        $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.CLASS.ordinal()] = 2;
                                    }
                                    catch(NoSuchFieldError nosuchfielderror1) { }
                                    try
                                    {
                                        $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.ACTION.ordinal()] = 3;
                                    }
                                    catch(NoSuchFieldError nosuchfielderror2) { }
                                    try
                                    {
                                        $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.CATEGORY.ordinal()] = 4;
                                    }
                                    catch(NoSuchFieldError nosuchfielderror3) { }
                                    try
                                    {
                                        $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.EXTRA.ordinal()] = 5;
                                    }
                                    catch(NoSuchFieldError nosuchfielderror4) { }
                                    try
                                    {
                                        $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.SCHEME.ordinal()] = 6;
                                    }
                                    catch(NoSuchFieldError nosuchfielderror5) { }
                                    try
                                    {
                                        $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.HOST.ordinal()] = 7;
                                    }
                                    catch(NoSuchFieldError nosuchfielderror6) { }
                                    try
                                    {
                                        $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.PORT.ordinal()] = 8;
                                    }
                                    catch(NoSuchFieldError nosuchfielderror7) { }
                                    try
                                    {
                                        $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.PATH.ordinal()] = 9;
                                    }
                                    catch(NoSuchFieldError nosuchfielderror8) { }
                                    try
                                    {
                                        $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.URI.ordinal()] = 10;
                                    }
                                    catch(NoSuchFieldError nosuchfielderror9) { }
                                    try
                                    {
                                        $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.FLAG.ordinal()] = 11;
                                    }
                                    catch(NoSuchFieldError nosuchfielderror10) { }
                                    try
                                    {
                                        $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.AUTHORITY.ordinal()] = 12;
                                    }
                                    catch(NoSuchFieldError nosuchfielderror11) { }
                                    try
                                    {
                                        $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.PRIORITY.ordinal()] = 13;
                                    }
                                    catch(NoSuchFieldError nosuchfielderror12) { }
                                    try
                                    {
                                        $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.QUERY.ordinal()] = 14;
                                    }
                                    catch(NoSuchFieldError nosuchfielderror13) { }
                                    try
                                    {
                                        $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.SSP.ordinal()] = 15;
                                    }
                                    catch(NoSuchFieldError nosuchfielderror14) { }
                                    try
                                    {
                                        $SwitchMap$soot$jimple$infoflow$android$iccta$Ic3Data$AttributeKind[Ic3Data.AttributeKind.TYPE.ordinal()] = 16;
                                    }
                                    catch(NoSuchFieldError nosuchfielderror15) { }
                                }
                            }

                            switch(_cls1..SwitchMap.soot.jimple.infoflow.android.iccta.Ic3Data.AttributeKind[attribute.getKind().ordinal()])
                            {
                            case 1: // '\001'
                                componentPackage = attribute.getValue(0);
                                destinationIntent.setComponent(componentPackage);
                                break;

                            case 2: // '\002'
                                componentClass = attribute.getValue(0).replace('/', '.');
                                destinationIntent.setComponentClass(componentClass.replace('/', '.'));
                                break;

                            case 3: // '\003'
                                destinationIntent.setAction(attribute.getValue(0));
                                break;

                            case 4: // '\004'
                                categories.addAll(attribute.getValueList());
                                break;

                            case 5: // '\005'
                                extras.addAll(attribute.getValueList());
                                break;

                            case 6: // '\006'
                                destinationIntent.setDataScheme(attribute.getValue(0));
                                break;

                            case 7: // '\007'
                                destinationIntent.setDataHost(attribute.getValue(0));
                                break;

                            case 8: // '\b'
                                destinationIntent.setDataPort(attribute.getIntValue(0));
                                break;

                            case 9: // '\t'
                                destinationIntent.setDataPath(attribute.getValue(0));
                                break;

                            case 10: // '\n'
                                destinationIntent.setData(attribute.getValue(0));
                                break;

                            case 11: // '\013'
                                flags.addAll(attribute.getIntValueList());
                                break;

                            case 12: // '\f'
                                destinationIntent.setAuthority(attribute.getValue(0));
                                break;

                            case 16: // '\020'
                                destinationIntent.setType(attribute.getValue(0));
                                break;
                            }
                        } else
                        {
                            if(categories.size() != 0)
                                destinationIntent.setCategories(categories);
                            if(extras.size() != 0)
                            {
                                Map extrasMap = new HashMap();
                                String extra;
                                for(Iterator iterator4 = extras.iterator(); iterator4.hasNext(); extrasMap.put(extra, "(.*)"))
                                    extra = (String)iterator4.next();

                                destinationIntent.setExtras(extrasMap);
                            }
                            if(flags.size() != 0)
                            {
                                int flagsInteger = 0;
                                for(Iterator iterator5 = flags.iterator(); iterator5.hasNext();)
                                {
                                    int flag = ((Integer)iterator5.next()).intValue();
                                    flagsInteger |= flag;
                                }

                                destinationIntent.setFlags(flagsInteger);
                            }
                            if(componentPackage != null && componentClass != null)
                                destinationIntent.setComponent((new StringBuilder()).append(componentPackage).append("/").append(componentClass).toString());
                            continue label0;
                        }
                    while(true);
                }

                loggingPoints.add(loggingPoint);
            }
        }

        result.setAnalysisTime((int)(application.getAnalysisEnd() - application.getAnalysisStart()));
        result.setLoggingPoints(loggingPoints);
        return result;
    }

    private static final Logger logger = LoggerFactory.getLogger(soot/jimple/infoflow/android/iccta/Ic3ResultLoader);

}
