package proyecto;

import java.sql.*;
import java.util.*;

public class CRUDMedicina {

    private final String URL = "jdbc:mysql://localhost:3306/farmacia";
    private final String USER = "root";
    private final String PASS = "";

    // Crear
    public void crear(Medicamento m) {
        String sql = "INSERT INTO medicamentos (codigo, nombre, cantidad, precio, comprador) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, m.getCodigo());
            ps.setString(2, m.getNombre());
            ps.setInt(3, m.getCantidad());
            ps.setDouble(4, m.getPrecio());
            ps.setString(5, m.getComprador()); // <-- agregado
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Leer
    public List<Medicamento> leer() {
        List<Medicamento> lista = new ArrayList<>();
        String sql = "SELECT * FROM medicamentos";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(new Medicamento(
                        rs.getString("codigo"),
                        rs.getString("nombre"),
                        rs.getInt("cantidad"),
                        rs.getDouble("precio"),
                        rs.getString("comprador") // <-- agregado
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Actualizar
    public void actualizar(String codigo, Medicamento m) {
        String sql = "UPDATE medicamentos SET nombre=?, cantidad=?, precio=?, comprador=? WHERE codigo=?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, m.getNombre());
            ps.setInt(2, m.getCantidad());
            ps.setDouble(3, m.getPrecio());
            ps.setString(4, m.getComprador()); // <-- agregado
            ps.setString(5, codigo);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Eliminar
    public void eliminar(String codigo) {
        String sql = "DELETE FROM medicamentos WHERE codigo=?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

