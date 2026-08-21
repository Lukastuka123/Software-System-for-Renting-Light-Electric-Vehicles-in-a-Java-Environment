/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository.db.impl;

import java.util.ArrayList;
import java.util.List;
import model.ApstraktnaDomenskaKlasa;
import repository.db.DbRepository;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import repository.db.DbConnectionFactory;

/**
 *
 * @author lukak
 */
public class DbRepositoryGeneric implements DbRepository<ApstraktnaDomenskaKlasa> {

    @Override
    public List<ApstraktnaDomenskaKlasa> getAll(ApstraktnaDomenskaKlasa param, String uslov) {
        List<ApstraktnaDomenskaKlasa> lista = new ArrayList<>();
        try {
            
            String upit = "Select * from "+ param.vratiNazivTabele();
            
            if(uslov != null)
                upit += uslov;
            System.out.println(upit);
            Statement st = DbConnectionFactory.getInstance().getConnection().createStatement();
            
            ResultSet rs = st.executeQuery(upit);
            lista = param.vratiListu(rs);
            
            
            rs.close();
            st.close();
           
        } catch (Exception ex) {
            ex.printStackTrace();
        }
         return lista;
    }

    @Override
    public int add(ApstraktnaDomenskaKlasa param) {
        int key = -1;
        try {
            String upit = "insert into "+ param.vratiNazivTabele() + "(" + param.vratiKoloneZaUbacivanje() + ") values(" + param.vratiVrednostiZaUbacivanje() +")";
            System.out.println(upit);
            Statement st = DbConnectionFactory.getInstance().getConnection().createStatement();
            st.executeUpdate(upit,Statement.RETURN_GENERATED_KEYS);
            
            ResultSet rs = st.getGeneratedKeys();
            
            if(rs.next()){
                key = rs.getInt(1);
            }
            st.close();
            
        } catch (SQLException ex) {
            Logger.getLogger(DbRepositoryGeneric.class.getName()).log(Level.SEVERE, null, ex);
        }
        return key;
    }

    @Override
    public void edit(ApstraktnaDomenskaKlasa param) {
        try {
            String upit = "Update "+ param.vratiNazivTabele() + " set " + param.vratiVrednostiZaIzmenu() + " where " + param.vratiPrimarniKljuc();
            Statement st = DbConnectionFactory.getInstance().getConnection().createStatement();
            st.executeUpdate(upit);
            st.close();
        } catch (SQLException ex) {
            Logger.getLogger(DbRepositoryGeneric.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void delete(ApstraktnaDomenskaKlasa param) throws Exception {
        try {
            String upit = "Delete from " + param.vratiNazivTabele() + " where " + param.vratiPrimarniKljuc();
            Statement st = DbConnectionFactory.getInstance().getConnection().createStatement();
            st.executeUpdate(upit);
            st.close();
        } catch (SQLException ex) {
            throw new Exception("Sistem ne moze da obrise ");
        }
    }

    @Override
    public List<ApstraktnaDomenskaKlasa> getAll() {
        return null;
    }
    
}
