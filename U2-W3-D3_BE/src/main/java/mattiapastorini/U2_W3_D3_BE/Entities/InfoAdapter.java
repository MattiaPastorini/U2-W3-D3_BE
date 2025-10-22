package mattiapastorini.U2_W3_D3_BE.Entities;

import mattiapastorini.U2_W3_D3_BE.Interface.DataSource;
import mattiapastorini.U2_W3_D3_BE.Interface.Info;

import java.util.Calendar;

// Adapter
public class InfoAdapter implements DataSource {
    private Info info;

    public InfoAdapter(Info info) {
        this.info = info;
    }

    @Override
    public String getNomeCompleto() {
        return info.getNome() + " " + info.getCognome();
    }

    @Override
    public int getEtà() {
        Calendar birth = Calendar.getInstance();
        birth.setTime(info.getDataDiNascita());
        Calendar today = Calendar.getInstance();
        int age = today.get(Calendar.YEAR) - birth.get(Calendar.YEAR);
        if (today.get(Calendar.DAY_OF_YEAR) < birth.get(Calendar.DAY_OF_YEAR)) age--;
        return age;
    }
}
