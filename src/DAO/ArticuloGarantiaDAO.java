package DAO;

import POJO.Articulo;
import POJO.ArticuloGarantia;
import POJO.Fabricante;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ArticuloGarantiaDAO implements InterfazDAO<ArticuloGarantia>{

    private ArticuloDAO adao;

    private final Connection con;

    public ArticuloGarantiaDAO() throws SQLException{
        this.con = ConexionBD.getInstancia().getConexion();
        adao = new ArticuloDAO();
    }

    @Override
    public ArrayList obtenerTodos() {
        //versíón con adao --> Poco eficiente!!!!!!!
        //mejor joins articulo, fabricante, categoria, articulogarantia
        ArrayList<Articulo> articulos = adao.obtenerTodos();
        ArrayList<ArticuloGarantia> articulosgarantia = new ArrayList<>();
        for(Articulo a:articulos){
            ArticuloGarantia ag = obtenerPorId(a.getIdArticulo());
            if (ag!=null){  //no es un articulogarantia
                articulosgarantia.add(ag);
            }
        }

        return articulosgarantia;
    }

    @Override
    public ArticuloGarantia obtenerPorId(int id) {
        Articulo a = adao.obtenerPorId(id);
        ArticuloGarantia ag = null;
        String sql = "SELECT  ag.duracion FROM articulogarantia  where ag.id_articulo=?";
        // Abrimos la tubería en el propio DAO mediante nuestra clase de apoyo DAO.ConexionBD
        try (PreparedStatement pstmt = con.prepareStatement(sql))
        {
            pstmt.setInt(1,id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    // Traducimos de Relacional a Orientado a Objetos (Mapeo)
                    ag = new ArticuloGarantia(
                            a.getIdArticulo(),
                            a.getNombre(),
                            a.getPrecio(),
                            a.isActivo(),
                            a.getFabricante(),
                            rs.getInt("ag.duracion")

                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener el fabricante con id : " +id + " " + e.getMessage());
        }
        return ag;
    }

    @Override
    public ArticuloGarantia obtenerPorNombre(String nombre) {
        return null;
    }


    @Override
    public boolean actualizar(ArticuloGarantia ag) {
        String sql = "UPDATE articulogarantia SET dureacion=? WHERE id_articulo=?";

        try (PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, ag.getDuracion());
            pstmt.setInt(2, ag.getIdArticulo());



            return pstmt.executeUpdate() > 0; // Devuelve true si afectó a alguna fila
        } catch (SQLException e) {
            System.err.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean insertar(ArticuloGarantia ag) {
        String sql = "INSERT INTO articulogarantia (id_articulo, duracion) VALUES (?, ?)";

        try (PreparedStatement pstmt = con.prepareStatement(sql)) {

            pstmt.setInt(1, ag.getIdArticulo());
            pstmt.setInt(2, ag.getDuracion());


            return pstmt.executeUpdate() > 0; // Devuelve true si afectó a alguna fila
        } catch (SQLException e) {
            System.err.println("Error al insertar: " + e.getMessage());
            return false;
        }
    }


    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM articulogarantia WHERE id_articulo = ?";

        try(PreparedStatement pstmt = con.prepareStatement(sql)){

            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;

        }catch (SQLException e){
            System.out.println("Error al eliminar el ag con id " + id + " " + e.getMessage());
            return  false;
        }
    }
}
