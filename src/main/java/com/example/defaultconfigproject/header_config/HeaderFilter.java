package com.example.defaultconfigproject.header_config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

public class HeaderFilter implements Filter {
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response,
                         FilterChain chain) throws IOException, ServletException {
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        addFooHeader(httpResponse);
        chain.doFilter(request, response);
    }

    public void addFooHeader(HttpServletResponse httpResponse) {
        httpResponse.setHeader("Foo", "Bar");
    }
}