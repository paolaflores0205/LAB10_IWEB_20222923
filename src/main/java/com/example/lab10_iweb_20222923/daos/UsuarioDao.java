package com.example.lab10_iweb_20222923.daos;

import com.example.lab10_iweb_20222923.dtos.UsuarioSelectorDto;

import java.sql.*;
import java.util.ArrayList;

public class UsuarioDao extends BaseDao{

    public ArrayList<UsuarioSelectorDto> selectorUsuarios(){
        ArrayList<UsuarioSelectorDto> lista=new ArrayList<>();

        String sql = """
                     select id_usuario, concat(nombres,' ',apellidos)
                     from usuario
                     order by apellidos, nombres;
                     """;

        try(Connection conn = this.getConnection();
            Statement s = conn.createStatement();
            ResultSet rs = s.executeQuery(sql)){

            while(rs.next()){
                UsuarioSelectorDto u = new UsuarioSelectorDto();
                u.setIdUsuario(rs.getInt(1));
                u.setNombreCompleto(rs.getString(2));
                lista.add(u);
            }

        }catch(SQLException e){
            e.printStackTrace();
            return null;
        }
        return lista;
    }



}
