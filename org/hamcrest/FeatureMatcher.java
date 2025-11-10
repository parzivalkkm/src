// Decompiled by Jad v1.5.8g. Copyright 2001 Pavel Kouznetsov.
// Jad home page: http://www.kpdus.com/jad.html
// Decompiler options: packimports(3) 
// Source File Name:   FeatureMatcher.java

package org.hamcrest;

import org.hamcrest.internal.ReflectiveTypeFinder;

// Referenced classes of package org.hamcrest:
//            TypeSafeDiagnosingMatcher, Matcher, Description

public abstract class FeatureMatcher extends TypeSafeDiagnosingMatcher
{

    public FeatureMatcher(Matcher subMatcher, String featureDescription, String featureName)
    {
        super(TYPE_FINDER);
        this.subMatcher = subMatcher;
        this.featureDescription = featureDescription;
        this.featureName = featureName;
    }

    protected abstract Object featureValueOf(Object obj);

    protected boolean matchesSafely(Object actual, Description mismatch)
    {
        Object featureValue = featureValueOf(actual);
        if(!subMatcher.matches(featureValue))
        {
            mismatch.appendText(featureName).appendText(" ");
            subMatcher.describeMismatch(featureValue, mismatch);
            return false;
        } else
        {
            return true;
        }
    }

    public final void describeTo(Description description)
    {
        description.appendText(featureDescription).appendText(" ").appendDescriptionOf(subMatcher);
    }

    private static final ReflectiveTypeFinder TYPE_FINDER = new ReflectiveTypeFinder("featureValueOf", 1, 0);
    private final Matcher subMatcher;
    private final String featureDescription;
    private final String featureName;

}
