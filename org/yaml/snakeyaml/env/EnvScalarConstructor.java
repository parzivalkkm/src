// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   EnvScalarConstructor.java

package org.yaml.snakeyaml.env;

import java.util.Collection;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.TypeDescription;
import org.yaml.snakeyaml.constructor.AbstractConstruct;
import org.yaml.snakeyaml.constructor.Constructor;
import org.yaml.snakeyaml.error.MissingEnvironmentVariableException;
import org.yaml.snakeyaml.nodes.*;

public class EnvScalarConstructor extends Constructor
{
    private class ConstructEnv extends AbstractConstruct
    {

        public Object construct(Node node)
        {
            String val = constructScalar((ScalarNode)node);
            Matcher matcher = EnvScalarConstructor.ENV_FORMAT.matcher(val);
            matcher.matches();
            String name = matcher.group("name");
            String value = matcher.group("value");
            String separator = matcher.group("separator");
            return apply(name, separator, value == null ? "" : value, getEnv(name));
        }

        final EnvScalarConstructor this$0;

        private ConstructEnv()
        {
            this$0 = EnvScalarConstructor.this;
            super();
        }

    }


    public EnvScalarConstructor()
    {
        super(new LoaderOptions());
        yamlConstructors.put(ENV_TAG, new ConstructEnv());
    }

    public EnvScalarConstructor(TypeDescription theRoot, Collection moreTDs, LoaderOptions loadingConfig)
    {
        super(theRoot, moreTDs, loadingConfig);
        yamlConstructors.put(ENV_TAG, new ConstructEnv());
    }

    public String apply(String name, String separator, String value, String environment)
    {
        if(environment != null && !environment.isEmpty())
            return environment;
        if(separator != null)
        {
            if(separator.equals("?") && environment == null)
                throw new MissingEnvironmentVariableException((new StringBuilder()).append("Missing mandatory variable ").append(name).append(": ").append(value).toString());
            if(separator.equals(":?"))
            {
                if(environment == null)
                    throw new MissingEnvironmentVariableException((new StringBuilder()).append("Missing mandatory variable ").append(name).append(": ").append(value).toString());
                if(environment.isEmpty())
                    throw new MissingEnvironmentVariableException((new StringBuilder()).append("Empty mandatory variable ").append(name).append(": ").append(value).toString());
            }
            if(separator.startsWith(":"))
            {
                if(environment == null || environment.isEmpty())
                    return value;
            } else
            if(environment == null)
                return value;
        }
        return "";
    }

    public String getEnv(String key)
    {
        return System.getenv(key);
    }

    public static final Tag ENV_TAG = new Tag("!ENV");
    public static final Pattern ENV_FORMAT = Pattern.compile("^\\$\\{\\s*((?<name>\\w+)((?<separator>:?(-|\\?))(?<value>\\S+)?)?)\\s*\\}$");


}
