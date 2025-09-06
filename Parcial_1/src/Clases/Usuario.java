package Clases;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    String nombre, apellidos, email, nickname, clave;
    private static List<Usuario> lista_usuarios = new ArrayList<>();

    public Usuario(String nombre, String apellidos, String email, String nickname, String clave) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.nickname = nickname;
        this.clave = clave;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getEmail() {
        return email;
    }

    public String getNickname() {
        return nickname;
    }

    public String getClave() {
        return clave;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }
    
    public static void guardarUsuario(String nombre, String apellidos, String email, String nickname, String clave) {
        Usuario nuevoUsuario = new Usuario(nombre, apellidos, email, nickname, clave);
        lista_usuarios.add(nuevoUsuario);
    }
    public static Usuario validarUsuario(String nickname, String clave) {
        for (int i = 0; i < lista_usuarios.size(); i++) {
             Usuario user = lista_usuarios.get(i);
        if (user.getNickname().equals(nickname) && user.getClave().equals(clave)) {
            return user;
        }
    }
    return null;
}
}
