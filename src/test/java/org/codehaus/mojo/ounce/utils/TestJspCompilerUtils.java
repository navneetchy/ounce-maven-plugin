package org.codehaus.mojo.ounce.utils;

import junit.framework.TestCase;

public class TestJspCompilerUtils
    extends TestCase
{
    public void testResolveCompilerTypeFromName()
    {
        assertEquals( "15", JspCompilerUtils.resolveJspCompilerType( "Tomcat 9", null ) );
    }

    public void testResolveCompilerNameFromType()
    {
        assertEquals( "Tomcat 9", JspCompilerUtils.resolveJspCompilerName( null, "15" ) );
    }

    public void testResolveCompilerTypePrefersNameMapping()
    {
        assertEquals( "15", JspCompilerUtils.resolveJspCompilerType( "Tomcat 9", "1" ) );
    }

    public void testResolveUnknownCompilerNameDefaultsToTomcat9()
    {
        assertEquals( "Tomcat 9", JspCompilerUtils.resolveJspCompilerName( "Tomcat External2", null ) );
        assertEquals( "15", JspCompilerUtils.resolveJspCompilerType( "Tomcat External2", null ) );
    }

    public void testResolveUnknownCompilerTypeDefaultsToTomcat9()
    {
        assertEquals( "Tomcat 9", JspCompilerUtils.resolveJspCompilerName( null, "999" ) );
        assertEquals( "15", JspCompilerUtils.resolveJspCompilerType( null, "999" ) );
    }

    public void testResolveBothGivenPrefersName()
    {
        assertEquals( "WebSphere 8.5", JspCompilerUtils.resolveJspCompilerName( "WebSphere 8.5", "15" ) );
        assertEquals( "9", JspCompilerUtils.resolveJspCompilerType( "WebSphere 8.5", "15" ) );
    }
}
