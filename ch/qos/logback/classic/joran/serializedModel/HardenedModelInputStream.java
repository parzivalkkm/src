// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   HardenedModelInputStream.java

package ch.qos.logback.classic.joran.serializedModel;

import ch.qos.logback.classic.model.*;
import ch.qos.logback.core.model.*;
import ch.qos.logback.core.model.conditional.*;
import ch.qos.logback.core.net.HardenedObjectInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class HardenedModelInputStream extends HardenedObjectInputStream
{

    public static List getWhilelist()
    {
        List whitelist = new ArrayList();
        whitelist.add(ch/qos/logback/core/model/Model.getName());
        whitelist.add(ch/qos/logback/core/model/Model.getName());
        whitelist.add(ch/qos/logback/core/model/IncludeModel.getName());
        whitelist.add(ch/qos/logback/core/model/InsertFromJNDIModel.getName());
        whitelist.add(ch/qos/logback/classic/model/RootLoggerModel.getName());
        whitelist.add(ch/qos/logback/core/model/ImportModel.getName());
        whitelist.add(ch/qos/logback/core/model/AppenderRefModel.getName());
        whitelist.add(ch/qos/logback/core/model/ComponentModel.getName());
        whitelist.add(ch/qos/logback/core/model/StatusListenerModel.getName());
        whitelist.add(ch/qos/logback/core/model/ShutdownHookModel.getName());
        whitelist.add(ch/qos/logback/core/model/NamedComponentModel.getName());
        whitelist.add(ch/qos/logback/core/model/AppenderModel.getName());
        whitelist.add(ch/qos/logback/core/model/EventEvaluatorModel.getName());
        whitelist.add(ch/qos/logback/core/model/DefineModel.getName());
        whitelist.add(ch/qos/logback/core/model/SequenceNumberGeneratorModel.getName());
        whitelist.add(ch/qos/logback/core/model/ImplicitModel.getName());
        whitelist.add(ch/qos/logback/classic/model/ReceiverModel.getName());
        whitelist.add(ch/qos/logback/classic/model/LoggerContextListenerModel.getName());
        whitelist.add(ch/qos/logback/core/model/conditional/ThenModel.getName());
        whitelist.add(ch/qos/logback/core/model/conditional/IfModel.getName());
        whitelist.add(ch/qos/logback/core/model/NamedModel.getName());
        whitelist.add(ch/qos/logback/classic/model/ContextNameModel.getName());
        whitelist.add(ch/qos/logback/core/model/ParamModel.getName());
        whitelist.add(ch/qos/logback/core/model/TimestampModel.getName());
        whitelist.add(ch/qos/logback/core/model/PropertyModel.getName());
        whitelist.add(ch/qos/logback/core/model/conditional/ElseModel.getName());
        whitelist.add(ch/qos/logback/classic/model/ConfigurationModel.getName());
        whitelist.add(ch/qos/logback/core/model/SiftModel.getName());
        whitelist.add(ch/qos/logback/classic/model/LoggerModel.getName());
        whitelist.add(ch/qos/logback/core/model/SerializeModelModel.getName());
        return whitelist;
    }

    public HardenedModelInputStream(InputStream is)
        throws IOException
    {
        super(is, getWhilelist());
    }
}
