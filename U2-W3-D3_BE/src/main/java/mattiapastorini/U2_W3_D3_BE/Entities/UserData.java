package mattiapastorini.U2_W3_D3_BE.Entities;

import mattiapastorini.U2_W3_D3_BE.Interface.DataSource;

// Classe che usa DataSource
public class UserData {
    private DataSource ds;

    public UserData(DataSource ds) {
        this.ds = ds;
    }

    public void getData() {
        System.out.println(ds.getNomeCompleto());
        System.out.println(ds.getEtà());
    }
}
