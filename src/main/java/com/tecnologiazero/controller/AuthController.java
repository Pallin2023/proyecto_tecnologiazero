package com.tecnologiazero.controller;
import com.tecnologiazero.dto.LoginRequest;
import com.tecnologiazero.model.Usuario;
import com.tecnologiazero.service.UsuarioService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController
@RequestMapping("/api/auth")
public class AuthController {
 private final UsuarioService service;
 public AuthController(UsuarioService service) { this.service=service; }
 @GetMapping("/estado") public Map<String,Object> estado(HttpServletRequest req) {
  HttpSession s=req.getSession(false);
  return Map.of("configurado",service.hayUsuarios(),"autenticado",s!=null && s.getAttribute("usuario")!=null);
 }
 @PostMapping("/login") public Map<String,Object> login(@RequestBody LoginRequest data, HttpServletRequest req) {
  Usuario u=service.autenticar(data.getUsuario(),data.getPassword());
  HttpSession old=req.getSession(false); if(old!=null) old.invalidate();
  HttpSession session=req.getSession(true); session.setAttribute("usuario",u.getUsuario()); session.setMaxInactiveInterval(1800);
  return Map.of("mensaje","Inicio de sesión correcto","usuario",u.getUsuario());
 }
 @PostMapping("/registrar-admin") public synchronized Map<String,Object> registrar(@RequestBody LoginRequest data) {
  if(service.hayUsuarios()) throw new RuntimeException("Ya existe un usuario. Inicia sesión.");
  if(data.getPassword()==null || data.getPassword().length()<8) throw new RuntimeException("La contraseña debe tener al menos 8 caracteres");
  service.registrar(data.getUsuario(),data.getPassword(),"ADMIN");
  return Map.of("mensaje","Administrador creado. Ahora inicia sesión.");
 }
 @PostMapping("/salir") public Map<String,Object> salir(HttpServletRequest req) {
  HttpSession s=req.getSession(false); if(s!=null)s.invalidate(); return Map.of("mensaje","Sesión cerrada");
 }
}