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
}
