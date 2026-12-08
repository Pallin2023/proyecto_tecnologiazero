package com.tecnologiazero.config;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
@Component
public class AccesoFilter extends OncePerRequestFilter {
 @Override protected void doFilterInternal(HttpServletRequest req,HttpServletResponse res,FilterChain chain) throws ServletException,IOException {
  String path=req.getRequestURI().substring(req.getContextPath().length());
  if(path.startsWith("/api/") && !path.startsWith("/api/auth/")) {
   HttpSession session=req.getSession(false);
   if(session==null || session.getAttribute("usuario")==null) {res.setStatus(401);res.setContentType("application/json;charset=UTF-8");res.getWriter().write("{\"error\":\"Inicia sesión para continuar\"}");return;}
  }
  chain.doFilter(req,res);
 }
}