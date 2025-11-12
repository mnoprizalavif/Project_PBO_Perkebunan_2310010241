/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pbo_2310010241;
import crud.TabelAdmin;
import crud.TabelDokumen;
import crud.TabelLaporan;
import crud.TabelUser;
import form.frameadmin;
import form.framedokumen;
import form.framelaporan;
import form.frameuser;
/**
 *
 * @author ACER
 */
public class PBO_2310010241 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       new frameadmin().setVisible(true);
       new framedokumen().setVisible(true);
       new framelaporan().setVisible(true);
       new frameuser().setVisible(true);
    }
    
}
